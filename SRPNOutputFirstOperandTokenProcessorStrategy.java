import java.util.Queue;

/**
 * The output first operand processor simply outputs what operand is on the top
 * of the operands container, if it finds the '=' character. If the container is
 * empty, it outputs the stack underflow exception message.
 */
public final class SRPNOutputFirstOperandTokenProcessorStrategy extends SRPNTokenProcessorStrategy {
    private static final Character IDENTIFYING_CHAR = '=';

    @Override
    public String processToken(
            final String token,
            final SRPNOperandsContainer operandsContainer,
            final Queue<String> output) {
        if (token.charAt(0) == IDENTIFYING_CHAR) {
            this.outputFirstOperand(token, operandsContainer, output);
            return token.substring(1);
        }
        return this.next.map((next) -> next.processToken(token, operandsContainer, output)).orElse(token);
    }

    private void outputFirstOperand(
            final String tokenFragment,
            final SRPNOperandsContainer operandsContainer,
            final Queue<String> output) {
        try {
            output.add(String.valueOf(operandsContainer.getFirstOperand()));
        } catch (final SRPNException error) {
            output.add(error.getMessage());
        }
    }
}
