/**
 * UC3 - Display Hello with Command-Line Argument or Default Message
 *
 * This program prints a personalized greeting.
 * If no argument is provided, it defaults to "World".
 *
 * @author Ashlesha
 */
public class HelloApp {

    public static void main(String[] args) {

        String name = (args.length > 0) ? args[0] : "World";
        System.out.println("Hello, " + name + "!");
    }
}