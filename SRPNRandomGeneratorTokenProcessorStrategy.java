import java.util.Queue;
import java.util.Random;

/**
 * The random generator token processor checks for the 'r' character and, if it
 * is found, pushes onto the operands container a randomized new number.
 */
public final class SRPNRandomGeneratorTokenProcessorStrategy extends SRPNTokenProcessorStrategy {
    private static final Character IDENTIFYING_CHAR = 'r';

    @Override
    protected String processToken(final String token, final SRPNOperandsContainer operandsContainer,
            final Queue<String> output) {
        if (token.charAt(0) == IDENTIFYING_CHAR) {
            this.pushRandomOperand(operandsContainer, output);
            return token.substring(1);
        }
        return this.next.map((next) -> next.processToken(token, operandsContainer, output)).orElse(token);
    }

    private void pushRandomOperand(final SRPNOperandsContainer operandsContainer, final Queue<String> output) {
        try {
            operandsContainer.push(new Random().nextInt());
        } catch (SRPNException error) {
            output.add(error.getMessage());
        }
    }
}
