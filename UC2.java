/**
 * UC2 - Display Hello with Command-Line Argument
 *
 * This program prints a personalized greeting using command-line input.
 * If no argument is provided, it defaults to "Hello, World!".
 *
 * @author Ashlesha
 */
public class HelloApp {

    public static void main(String[] args) {

        if (args.length > 0) {
            String name = args[0];
            System.out.println("Hello, " + name + "!");
        } else {
            System.out.println("Hello, World!");
        }
    }
}