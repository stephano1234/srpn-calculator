import java.util.Optional;

/**
 * Each object of the operator enum represents an arithmetic operation. Each
 * operator knows how to return the result after being given the two necessary
 * operands. All the operators are saturated.
 */
public enum SRPNOperator {
    ADD {
        @Override
        public final Integer performOperation(final int firstOperand, final int secondOperand) {
            return this.performSaturatedAddition(firstOperand, secondOperand);
        }
    },
    SUB {
        @Override
        public final Integer performOperation(final int firstOperand, final int secondOperand) {
            return this.performSaturatedAddition(firstOperand, -secondOperand);
        }
    },
    MUL {
        @Override
        public final Integer performOperation(final int firstOperand, final int secondOperand) {
            return this.performSaturatedMultiplication(firstOperand, secondOperand);
        }
    },
    DIV {
        @Override
        public final Integer performOperation(final int firstOperand, final int secondOperand)
                throws SRPNDivisionByZeroException {
            if (secondOperand == 0) {
                throw new SRPNDivisionByZeroException();
            }
            return firstOperand / secondOperand;
        }
    },
    MOD {
        @Override
        public final Integer performOperation(final int firstOperand, final int secondOperand)
                throws SRPNDivisionByZeroException {
            if (secondOperand == 0) {
                throw new SRPNDivisionByZeroException();
            }
            return firstOperand % secondOperand;
        }
    },
    EXP {
        @Override
        public final Integer performOperation(final int firstOperand, final int secondOperand)
                throws SRPNNegativePowerException {
            return this.performSaturatedExponentiation(firstOperand, secondOperand);
        }
    };

    /**
     * Performs the operation given the operands.
     * 
     * @param firstOperand  The first operand. Using a non reversed notation, it
     *                      would be on the left hand side of the expression.
     * 
     * @param secondOperand The second operand. Using a non reversed notation, it
     *                      would be on the right hand side of the expression.
     * 
     * @return The numerical result of the operation.
     * 
     * @throws SRPNArithmeticException If it tries to perform any non permitted
     *                                 arithmetic operation. For example, trying to
     *                                 divide any number by zero.
     */
    public abstract Integer performOperation(int firstOperand, int secondOperand)
            throws SRPNArithmeticException;

    /**
     * This method provides the operator object given its string symbol, or nothing
     * if the character is not one of the symbols (+ - * / % ^).
     * 
     * @param operator The operator symbol.
     * 
     * @return The operator enum object.
     */
    public static Optional<SRPNOperator> getOperatorBySymbol(final String operator) {
        switch (operator) {
            case "+":
                return Optional.of(ADD);
            case "-":
                return Optional.of(SUB);
            case "*":
                return Optional.of(MUL);
            case "/":
                return Optional.of(DIV);
            case "%":
                return Optional.of(MOD);
            case "^":
                return Optional.of(EXP);
            default:
                return Optional.empty();
        }
    }

    /*
     * The next three private methods take care of saturating the result of the
     * operations.
     */

    protected Integer performSaturatedAddition(final int firstOperand, final int secondOperand) {
        if (firstOperand > 0 && secondOperand > 0 && firstOperand > Integer.MAX_VALUE - secondOperand) {
            return Integer.MAX_VALUE;
        }
        if (firstOperand < 0 && secondOperand < 0 && firstOperand < Integer.MIN_VALUE - secondOperand) {
            return Integer.MIN_VALUE;
        }
        return firstOperand + secondOperand;
    }

    protected Integer performSaturatedMultiplication(final int firstOperand, final int secondOperand) {
        if (firstOperand > 0 && secondOperand > 0 && firstOperand > Integer.MAX_VALUE / secondOperand) {
            return Integer.MAX_VALUE;
        }
        if (firstOperand > 0 && secondOperand < 0 && firstOperand > Integer.MIN_VALUE / secondOperand) {
            return Integer.MIN_VALUE;
        }
        if (firstOperand < 0 && secondOperand > 0 && firstOperand < Integer.MIN_VALUE / secondOperand) {
            return Integer.MIN_VALUE;
        }
        if (firstOperand < 0 && secondOperand < 0 && firstOperand < Integer.MAX_VALUE / secondOperand) {
            return Integer.MAX_VALUE;
        }
        return firstOperand * secondOperand;
    }

    protected Integer performSaturatedExponentiation(final int firstOperand, int secondOperand)
            throws SRPNNegativePowerException {
        if (secondOperand < 0) {
            throw new SRPNNegativePowerException();
        }
        Integer result = 1;
        while (secondOperand-- > 0) {
            result = this.performSaturatedMultiplication(result, firstOperand);
        }
        return result;
    }
}
