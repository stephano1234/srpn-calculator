import java.util.Queue;

/**
 * The output operands token processor checks for the 'd' character and, if it
 * is found, it outputs the complete list of operands in the container at the
 * moment. If the container is empty, it outputs the stack underflow exception
 * message.
 */
public final class SRPNOutputOperandsTokenProcessorStrategy extends SRPNTokenProcessorStrategy {
    private static final Character IDENTIFYING_CHAR = 'd';

    @Override
    public String processToken(
            final String token,
            final SRPNOperandsContainer operandsContainer,
            final Queue<String> output) {
        if (token.charAt(0) == IDENTIFYING_CHAR) {
            this.outputOperands(token, operandsContainer, output);
            return token.substring(1);
        }
        return this.next.map((next) -> next.processToken(token, operandsContainer, output)).orElse(token);
    }

    private void outputOperands(
            final String tokenFragment,
            final SRPNOperandsContainer operandsContainer,
            final Queue<String> output) {
        try {
            operandsContainer.forEachOperands((operand) -> output.add(String.valueOf(operand)));
        } catch (final SRPNStackUnderflowException error) {
            output.add(error.getMessage());
        }
    }
}
