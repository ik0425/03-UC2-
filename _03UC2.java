/**
 * 03UC2.java - UC2: Personalized Greeting
 * UC 1: Display "Hello World" - Basic console output.
 * UC 2: Display User Name - Accepts a command-line argument for a personalized greeting.
 * @author Ishita Kumar
 * @version 1.0
 * @since UC1
 */

public class _03UC2 {

    /**
     * Entry point of the application.
     * @param args Command-line arguments. args[0] is expected to be a user's name.
     */
    public static void main(String[] args) {
        // Check if there is at least one argument to avoid ArrayIndexOutOfBoundsException
        if (args.length > 0) {
            String name = args[0]; // Access first argument via array indexing
            System.out.println("Hello, " + name + "!"); // Concatenate strings with +
        } else {
            System.out.println("Hello, World!");
        }
    }
}