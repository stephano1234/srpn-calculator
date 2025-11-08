import java.util.Queue;

/**
 * The operation token processor looks for an operator symbol number. After
 * capturing one, it performs the operation against the operands container. If
 * the container has less than two operands, it outputs the stack underflow
 * exception message. It may also display an arithmetic exception message if the
 * operation is mathematically incorrect.
 */
public final class SRPNOperationTokenProcessorStrategy extends SRPNTokenProcessorStrategy {
    @Override
    protected String processToken(
            final String token,
            final SRPNOperandsContainer operandsContainer,
            final Queue<String> output) {
        return SRPNOperator.getOperatorBySymbol(token.substring(0, 1))
                .stream()
                .peek((operator) -> this.performOperation(operandsContainer, operator, output))
                .findAny()
                .map((operator) -> token.substring(1))
                .or(() -> this.next.map((next) -> next.processToken(token, operandsContainer, output)))
                .orElse(token);
    }

    private void performOperation(
            final SRPNOperandsContainer operandsContainer,
            final SRPNOperator operator,
            final Queue<String> output) {
        try {
            operandsContainer.performOperation(operator);
        } catch (SRPNException error) {
            output.add(error.getMessage());
        }
    }
}
