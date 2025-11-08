import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Arrays;
import java.util.stream.Collectors;

public class SRPNTest {
    private Integer totalTests = 0;
    private Integer totalPassedTests = 0;

    public static void main(String[] args) {
        final SRPNTest srpnTest = new SRPNTest();
        srpnTest.test("1", new String[] { "10", "2", "+", "=" }, new String[] { "12" });
        srpnTest.test("2", new String[] { "11", "3", "-", "=" }, new String[] { "8" });
        srpnTest.test("3", new String[] { "9", "4", "*", "=" }, new String[] { "36" });
        srpnTest.test("4", new String[] { "11", "3", "/", "=" }, new String[] { "3" });
        srpnTest.test("5", new String[] { "11", "3", "%", "=" }, new String[] { "2" });
        srpnTest.test("6", new String[] { "4", "3", "^", "=" }, new String[] { "64" });
        srpnTest.test("7", new String[] { "-4", "3", "^", "=" }, new String[] { "-64" });
        srpnTest.test("8", new String[] { "4", "-3", "^" }, new String[] { "Negative power." });
        srpnTest.test("9", new String[] { "3", "3", "*", "4", "4", "*", "+", "=" }, new String[] { "25" });
        srpnTest.test("10", new String[] { "1234", "2345", "3456", "d", "+", "d", "+", "d", "=" },
                new String[] { "1234", "2345", "3456", "1234", "5801", "7035", "7035" });
        srpnTest.test("11", new String[] { "10000000000", "d" }, new String[] { "2147483647" });
        srpnTest.test("12", new String[] { "-10000000000", "d" }, new String[] { "-2147483648" });
        srpnTest.test("13", new String[] { "2147483646", "1", "+", "=" }, new String[] { "2147483647" });
        srpnTest.test("14", new String[] { "2147483647", "1", "+", "=" }, new String[] { "2147483647" });
        srpnTest.test("15", new String[] { "-2147483647", "1", "-", "=" }, new String[] { "-2147483648" });
        srpnTest.test("16", new String[] { "-2147483648", "1", "-", "=" }, new String[] { "-2147483648" });
        srpnTest.test("17", new String[] { "-2147483647", "1", "-", "=", "20", "-", "=" },
                new String[] { "-2147483648", "-2147483648" });
        srpnTest.test("18", new String[] { "100000", "0", "-", "d", "*", "=" },
                new String[] { "100000", "Stack underflow.", "100000" });
        srpnTest.test("19", new String[] { "100000", "100000", "*", "=" }, new String[] { "2147483647" });
        srpnTest.test("20", new String[] { "100000", "-100000", "*", "=" }, new String[] { "-2147483648" });
        srpnTest.test("21", new String[] { "-100000", "100000", "*", "=" }, new String[] { "-2147483648" });
        srpnTest.test("22", new String[] { "-100000", "-100000", "*", "=" }, new String[] { "2147483647" });
        srpnTest.test("23", new String[] { "100000", "3", "^", "=" }, new String[] { "2147483647" });
        srpnTest.test("24", new String[] { "-100000", "3", "^", "=" }, new String[] { "-2147483648" });
        srpnTest.test("25", new String[] { "" }, new String[] { "" });
        srpnTest.test("26", new String[] { "         " }, new String[] { "" });
        srpnTest.test("27", new String[] { "    3    =    " }, new String[] { "3" });
        srpnTest.test("28", new String[] { "1", "+" }, new String[] { "Stack underflow." });
        srpnTest.test("29", new String[] { "1+" }, new String[] { "Stack underflow." });
        srpnTest.test("30", new String[] { "=" }, new String[] { "Stack underflow." });
        srpnTest.test("31", new String[] { "1=" }, new String[] { "1" });
        srpnTest.test("32", new String[] { "1+1=" }, new String[] { "Stack underflow.", "1" });
        srpnTest.test("33", new String[] { "1+1==" }, new String[] { "Stack underflow.", "1", "1" });
        srpnTest.test("34", new String[] { "1+1==", "=" }, new String[] { "Stack underflow.", "1", "1", "1" });
        srpnTest.test("35", new String[] { "1+1", "d" }, new String[] { "Stack underflow.", "1", "1" });
        srpnTest.test("36", new String[] { "1 + 1d" }, new String[] { "Stack underflow.", "1", "1" });
        srpnTest.test("37", new String[] { "10", "5", "-5", "+", "/" }, new String[] { "Division by 0." });
        srpnTest.test("38", new String[] { "10 5 -5 + /", "d" }, new String[] { "Division by 0.", "10", "0" });
        srpnTest.test("39", new String[] { "10 5 -5+/", "d" }, new String[] { "Division by 0.", "10", "0" });
        srpnTest.test("40", new String[] { "# This is a comment #", "1 2 + # And so is this #", "d" },
                new String[] { "3" });
        srpnTest.test("41", new String[] { "5 #This is a comment", "1 2 + that finishes on the next line# 5*d" },
                new String[] { "25" });
        srpnTest.test("42", new String[] { "#1 2 ## 3 4#", "=" }, new String[] { "Stack underflow." });
        srpnTest.test("43", new String[] { "#1 2#5# 3 4#", "d" }, new String[] { "5" });
        srpnTest.test("44", new String[] { "a#b#c#d", "e" }, new String[] {
                "Unrecognised operator or operand \"a\".",
                "Unrecognised operator or operand \"c\"." });
        srpnTest.test("45", new String[] { "##c##" }, new String[] {
                "Unrecognised operator or operand \"c\"." });
        srpnTest.test("46", new String[] { "1 2 3#", "4 5 6#", "+-=" }, new String[] { "-4" });
        srpnTest.test("47", new String[] { "d" }, new String[] { "Stack underflow." });
        srpnTest.test("48", new String[] { "3 3 ^ 3 ^ 3 ^=" }, new String[] { "2147483647" });
        srpnTest.test("49", new String[] { "3 3 ^ 3 ^ 3 ^=d" }, new String[] { "2147483647", "2147483647" });
        srpnTest.test("50", new String[] { "1 1 1 1 1 1 1 1 1 1 1 1 1 1 1 1 1 1 1 1 1 1 1 1d" },
                new String[] { "Stack overflow.", "1", "1", "1", "1", "1",
                        "1", "1", "1", "1", "1", "1", "1",
                        "1", "1", "1", "1", "1", "1", "1",
                        "1", "1", "1", "1" });
        srpnTest.test("51", new String[] { "1+=2d" }, new String[] { "Stack underflow.", "1", "1", "2" });
        srpnTest.test("52", new String[] { "1+2=3=4d" },
                new String[] { "Stack underflow.", "2", "3", "1", "2", "3", "4" });
        srpnTest.test("53", new String[] { "1+3=4=5*d" },
                new String[] { "Stack underflow.", "3", "4", "1", "3", "20" });
        srpnTest.test("54", new String[] { "1+=d" }, new String[] { "Stack underflow.", "1", "1" });
        srpnTest.test("55", new String[] { "-1--1=d" }, new String[] { "Stack underflow.", "-1", "-1", "-1" });
        srpnTest.test("56", new String[] { "11+1+1+d" }, new String[] { "Stack underflow.", "13" });
        srpnTest.test("57", new String[] { "3 3*4 4*+=d" }, new String[] { "25", "25" });
        srpnTest.test("58", new String[] { "100 3d2=200*+d=" }, new String[] { "100", "3", "2", "100", "403", "403" });
        srpnTest.printResults();
    }

    private void test(final String testId, final String[] commandLines, final String[] expectedLines) {
        final SRPN srpn = new SRPN((line) -> System.out.println(line));
        final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        final PrintStream consoleOut = System.out;
        System.setOut(new PrintStream(outputStream));
        try {
            for (final String commandLine : commandLines) {
                srpn.processCommand(commandLine);
            }
            final String[] actualLines = outputStream.toString().split(System.lineSeparator());
            System.setOut(consoleOut);
            if (expectedLines.length != actualLines.length || Arrays.mismatch(expectedLines, actualLines) != -1) {
                System.out.println(String.format("Test ID: %s", testId));
                this.printCommandLines(commandLines);
                this.printFailedMessage(expectedLines, actualLines);
                return;
            }
            this.totalPassedTests++;
        } catch (Exception e) {
            System.err.println("ERROR");
            e.printStackTrace();
        } finally {
            System.setOut(consoleOut);
            this.totalTests++;
        }
    }

    private void printCommandLines(final String[] commandLines) {
        System.out.println(
                String.format("Input:\n%s", Arrays.stream(commandLines).collect(Collectors.joining("\n\t", "\t", ""))));
    }

    private void printFailedMessage(final String[] expectedLines, final String[] actualLines) {
        System.out.println("FAILED");
        System.out.println(String.format("Expected output:\n%s\nActual output:\n%s",
                Arrays.stream(expectedLines).collect(Collectors.joining("\n\t", "\t", "")),
                Arrays.stream(actualLines).collect(Collectors.joining("\n\t", "\t", ""))));
    }

    private void printResults() {
        System.out.println(String.format("Tests run: %d", this.totalTests));
        System.out.println(String.format("Tests passed: %d", this.totalPassedTests));
        if (this.totalTests - this.totalPassedTests > 0) {
            System.out.println(String.format("Tests failed: %d", this.totalTests - this.totalPassedTests));
        }
    }
}
