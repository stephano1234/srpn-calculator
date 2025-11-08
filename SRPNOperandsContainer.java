import java.util.ArrayDeque;
import java.util.Deque;
import java.util.function.Consumer;

/**
 * The operands stack. It has a maximun size of 23. Operations can only be
 * performed when there are at least two operands on the stack, as they are to
 * be popped from it. After the operation is performed one new operand is pushed
 * onto the stack.
 */
public final class SRPNOperandsContainer {
    public static final Integer MAX_STORAGE_CAPACITY = 23;
    private final Deque<Integer> operands = new ArrayDeque<>(MAX_STORAGE_CAPACITY);

    /**
     * Pushes the operand onto the stack.
     * 
     * @param operand The operand.
     * 
     * @throws SRPNStackOverflowException If the size exceeds the max capacity
     *                                    after the push.
     */
    public void push(final int operand) throws SRPNStackOverflowException {
        if (this.operands.size() == MAX_STORAGE_CAPACITY) {
            throw new SRPNStackOverflowException();
        }
        this.operands.push(operand);
    }

    /**
     * Gets the operand on the top of the stack.
     * 
     * @return The first operand to be processed.
     * 
     * @throws SRPNStackUnderflowException If the stack is empty.
     */
    public Integer getFirstOperand() throws SRPNStackUnderflowException {
        if (this.operands.isEmpty()) {
            throw new SRPNStackUnderflowException();
        }
        return this.operands.peek();
    }

    /**
     * Executes the provided action per each operand, starting from the bottom of
     * the stack to the top.
     * 
     * @param action The action to be executed.
     * 
     * @throws SRPNStackUnderflowException If the stack is empty.
     */
    public void forEachOperands(final Consumer<Integer> action) throws SRPNStackUnderflowException {
        if (this.operands.isEmpty()) {
            throw new SRPNStackUnderflowException();
        }
        this.operands.descendingIterator().forEachRemaining(action);
    }

    /**
     * Performs the operations given the operator. If successful, it pops two
     * operands from the stack, and pushes the result as a new operand onto the
     * stack.
     * 
     * @param operator The operator.
     * 
     * @throws SRPNArithmeticException     If an arithmetic exception occurs whilst
     *                                     performing the operation.
     * 
     * @throws SRPNStackUnderflowException If less than two operands are on the
     *                                     stack when the operation is performed.
     */
    public void performOperation(final SRPNOperator operator)
            throws SRPNArithmeticException, SRPNStackUnderflowException {
        if (this.operands.size() < 2) {
            throw new SRPNStackUnderflowException();
        }
        /*
         * The next three statements are to make sure that the order of the popped
         * operands are correct to be passed to the operator. The first operand to be
         * popped should be on the right hand side of the arithmetic operation.
         */
        final Integer[] operands = new Integer[] { this.operands.pop(), this.operands.pop() };
        final Integer firstOperand = operands[1];
        final Integer secondOperand = operands[0];
        try {
            final Integer result = operator.performOperation(firstOperand, secondOperand);
            this.push(result);
        } catch (SRPNArithmeticException error) {
            /*
             * The next two statements are to rollback the changes done on the operands
             * stack to perform the failed operation, so that the two operands do not get
             * lost.
             */
            this.push(firstOperand);
            this.push(secondOperand);
            throw error;
        }
    }
}
