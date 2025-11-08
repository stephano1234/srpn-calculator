import java.util.Iterator;
import java.util.function.Consumer;

/**
 * The SRPN emulates the behavior of a saturated reverse polish notation
 * calculator on the command line interface. Bellow are some of its main
 * characteristics:
 * 
 * - The available operation symbols are '+' for addition, '-' for subtraction,
 * '*' for multiplication, '/' for integer division, '%' for mod, and '^' for
 * exponentiation.
 * 
 * - "Division by 0." is thrown when the number zero is the second operand of a
 * division operation (/ and %).
 * 
 * - "Negative power." is thrown when a negative number is the second operand of
 * a exponential operation.
 * 
 * - The data structure is a stack that stores the numbers inputted and
 * calculated. The stack max size is 23.
 * 
 * - "Stack overflow." is thrown when any value is pushed onto a max sized
 * stack.
 * 
 * - "Stack underflow." is thrown when a value tries to be accessed from an
 * empty stack.
 * 
 * - "Unrecognised operator or operand [inputted character]." is thrown when a
 * character other than a number, 'r', 'd', '+', '-', '*', '/', '%', '^', and
 * '=' is inputted.
 * 
 * - 'r' is the random generating key.
 * 
 * - 'd' prints all the numbers on the stack.
 * 
 * - '=' prints the number on the top of the stack.
 * 
 * - '#' indicates that the next tokens should not be processed as they are
 * only comments until another '#' is inputted, therefore closing the commented
 * sequence of inputs.
 */
public final class SRPN {
  private final SRPNOperandsContainer operandsContainer = new SRPNOperandsContainer();
  private final SRPNTokenizer tokenizer = new SRPNTokenizer();
  private final SRPNTokenProcessor tokenProcessor = new SRPNTokenProcessor(this.operandsContainer);
  private final Consumer<String> lineProcessor;

  /**
   * @param lineProcessor The action to be applied on each output line.
   */
  public SRPN(final Consumer<String> lineProcessor) {
    this.lineProcessor = lineProcessor;
  }

  /**
   * This is the entry point of the calculator.
   * It processes each line, and produces the output
   * directly on the console.
   * 
   * @param line The inputted line.
   */
  public void processCommand(final String line) {
    final String[] tokens = this.tokenizer.tokenize(line);
    final Iterator<String> output = this.tokenProcessor.process(tokens);
    output.forEachRemaining(this.lineProcessor);
  }
}
