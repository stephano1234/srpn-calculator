import java.util.Queue;
import java.util.regex.Pattern;

/**
 * The push token processor looks for a number, which can be signed. After
 * capturing one, it pushes the number onto the operands container for future
 * operations. If the container reaches its maximum capacity, it outputs the
 * stack overflow exception message.
 */
public final class SRPNPushTokenProcessorStrategy extends SRPNTokenProcessorStrategy {
    private static final Pattern SIGNED_NUMBER = Pattern.compile("^(-)?[0-9]+");

    @Override
    public String processToken(
            final String token,
            final SRPNOperandsContainer operandsContainer,
            final Queue<String> output) {
        return SIGNED_NUMBER.matcher(token)
                .results()
                .filter((result) -> result.start() == 0)
                .peek((result) -> this.pushOperand(result.group(), operandsContainer, output))
                .findAny()
                .map((result) -> token.substring(result.end()))
                .or(() -> this.next.map((next) -> next.processToken(token, operandsContainer, output)))
                .orElse(token);
    }

    private void pushOperand(
            final String tokenFragment,
            final SRPNOperandsContainer operandsContainer,
            final Queue<String> output) {
        try {
            operandsContainer.push(this.convertToInt(tokenFragment));
        } catch (SRPNException error) {
            output.add(error.getMessage());
        }
    }

    /**
     * This method converts the given digits to an int variable. It takes care of
     * returning the integer already saturated.
     */
    private int convertToInt(String digits) {
        final boolean isNegative = digits.charAt(0) == '-';
        if (isNegative) {
            digits = digits.substring(1);
        }
        while (digits.length() > 1 && digits.charAt(0) == '0') {
            digits = digits.substring(1);
        }
        final String signedDigits = (isNegative ? "-" : "").concat(digits);
        if (digits.length() < 10) {
            return Integer.valueOf(signedDigits);
        }
        final Integer limit = isNegative ? Integer.MIN_VALUE : Integer.MAX_VALUE;
        if (digits.length() > 10) {
            return limit;
        }
        final String absLimitString = limit.toString().substring(isNegative ? 1 : 0);
        for (int i = 0; i < absLimitString.length(); i++) {
            if (absLimitString.charAt(i) < digits.charAt(i)) {
                return limit;
            }
        }
        return Integer.valueOf(signedDigits);
    }
}
