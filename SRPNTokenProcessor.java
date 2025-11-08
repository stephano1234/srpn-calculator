import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;

/**
 * The token processor is responsible for defining the list of processor
 * concrete strategies to be applied to each token. It then creates a list of
 * output lines, that will be returned when all the tokens of
 * a single line are processed.
 */
public final class SRPNTokenProcessor {
    private final SRPNOperandsContainer operandsContainer;
    private final SRPNTokenProcessorStrategy strategy = SRPNTokenProcessorStrategy.chain(
            new SRPNUnrecognisedTokenProcessorStrategy(),
            new SRPNRandomGeneratorTokenProcessorStrategy(),
            new SRPNOutputFirstOperandTokenProcessorStrategy(),
            new SRPNOutputOperandsTokenProcessorStrategy(),
            new SRPNPushTokenProcessorStrategy(),
            new SRPNOperationTokenProcessorStrategy());

    public SRPNTokenProcessor(final SRPNOperandsContainer operandsContainer) {
        this.operandsContainer = operandsContainer;
    }

    /**
     * This is the method that will receive the list of tokens, process each of
     * them, and return a list of output lines.
     * 
     * @param tokens The list of tokens in a line.
     * 
     * @return The output lines.
     */
    public Iterator<String> process(final String[] tokens) {
        final Queue<String> output = new LinkedList<>();
        for (final String token : tokens) {
            this.strategy.process(token, operandsContainer, output);
        }
        return output.iterator();
    }
}
