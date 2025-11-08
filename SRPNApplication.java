import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class SRPNApplication {
  public static void main(final String[] args) {
    final SRPN srpn = new SRPN(System.out::println);
    final BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

    try {
      while (true) {
        final String command = reader.readLine();

        if (command == null) {
          System.exit(0);
        }

        srpn.processCommand(command);
      }
    } catch (final IOException e) {
      System.err.println(e.getMessage());
      System.exit(1);
    }
  }
}