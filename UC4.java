/**
 * UC4 - Display Hello with Multiple Command-Line Arguments
 *
 * This program prints a greeting for multiple names.
 * If no arguments are provided, it defaults to "World".
 *
 * @author Ashlesha
 */
public class HelloApp {

    public static void main(String[] args) {

        String name;

        if (args.length > 0) {
            name = String.join(", ", args);
        } else {
            name = "World";
        }

        System.out.println("Hello, " + name + "!");
    }
}