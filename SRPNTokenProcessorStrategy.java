import java.util.Optional;
import java.util.Queue;

/**
 * The token processor strategy is an abstraction for each concrete token
 * processor implementation. A token processor might add output lines and change
 * the operands of the calculator. It provides a way to chain the concrete
 * processors, so that each on can call the next.
 */
public abstract class SRPNTokenProcessorStrategy {
    /**
     * The next processor to be called.
     */
    protected Optional<SRPNTokenProcessorStrategy> next;

    /**
     * Links a group of concrete token processors in the exact order
     * applied to the parameters. Therefore, the next processor of a token processor
     * in the list will be the subsequent processor. The last token processor on the
     * sequence receives an empty optional.
     * 
     * @param firstStrategy   The first concrete token processor strategy.
     * 
     * @param otherStrategies The sequence of concrete token processor strategies
     *                        from second to last.
     * 
     * @return The first concrete token processor strategy.
     */
    public static SRPNTokenProcessorStrategy chain(
            final SRPNTokenProcessorStrategy firstStrategy,
            final SRPNTokenProcessorStrategy... otherStrategies) {
        SRPNTokenProcessorStrategy currentStrategy = firstStrategy;
        for (SRPNTokenProcessorStrategy strategy : otherStrategies) {
            currentStrategy.next = Optional.of(strategy);
            currentStrategy = strategy;
        }
        currentStrategy.next = Optional.empty();
        return firstStrategy;
    }

    /**
     * Processes the token with this processor as the starting point. If there is
     * any remaining unprocessed token fragment, the token processing chain starts
     * again with this processor as the starting point.
     * 
     * @param token             The token to be processed.
     * 
     * @param operandsContainer The container of operands.
     * 
     * @param output            The queue of lines to be outputted.
     */
    public final void process(
            final String token,
            final SRPNOperandsContainer operandsContainer,
            final Queue<String> output) {
        final String cleanedToken = token.trim();
        if (cleanedToken.isEmpty()) {
            return;
        }
        final String remainingToken = this.processToken(token, operandsContainer, output);
        this.process(remainingToken, operandsContainer, output);
    }

    /**
     * Processes the token.
     * 
     * @param token             The token to be processed.
     * 
     * @param operandsContainer The container of operands.
     * 
     * @param output            The queue of lines to be outputted.
     * 
     * @return The remaining unprocessed token fragment.
     */
    protected abstract String processToken(
            final String token,
            final SRPNOperandsContainer operandsContainer,
            final Queue<String> output);
}
