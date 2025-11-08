import java.util.Queue;
import java.util.regex.Pattern;

/**
 * The unrecognised token processor checks if the next character in the token is
 * acceptable. If the character is not a special one ('d' and 'r'), an
 * arithmetic operator symbol ('=', '%', '*', '^', '+', '-', '/'), or a number;
 * it will ouput the proper error message to the user, and, as usual, return the
 * remaining token to continue the processing.
 */
public final class SRPNUnrecognisedTokenProcessorStrategy extends SRPNTokenProcessorStrategy {
    private static final Pattern ACCEPTED_CHARS = Pattern.compile("[0-9dr\\=\\%\\*\\^\\+\\-\\/]");

    @Override
    public String processToken(final String token, final SRPNOperandsContainer operandsContainer,
            final Queue<String> output) {
        final String nextChar = token.substring(0, 1);
        if (ACCEPTED_CHARS.matcher(nextChar).matches()) {
            return this.next.map((next) -> next.processToken(token, operandsContainer, output)).orElse(token);
        }
        output.add(String.format("Unrecognised operator or operand \"%s\".", nextChar));
        return token.substring(1);
    }
}
