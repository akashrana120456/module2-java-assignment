// Q9: Custom exception InvalidAgeException, handled and logged to a file
// using java.util.logging.
import java.util.logging.FileHandler;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;
import java.io.IOException;

public class Q9_CustomExceptionWithLogging {

    static class InvalidAgeException extends Exception {
        InvalidAgeException(String message) {
            super(message);
        }
    }

    static void checkAge(int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("Age " + age + " is below the required minimum of 18.");
        }
    }

    public static void main(String[] args) throws IOException {
        Logger logger = Logger.getLogger("Q9_CustomExceptionWithLogging");
        FileHandler fileHandler = new FileHandler("invalid_age.log", true); // append mode
        fileHandler.setFormatter(new SimpleFormatter());
        logger.addHandler(fileHandler);

        int age = 15;
        try {
            checkAge(age);
            System.out.println("Age " + age + " is valid.");
        } catch (InvalidAgeException e) {
            logger.log(Level.SEVERE, "Invalid age encountered", e);
            System.out.println("Exception logged to invalid_age.log: " + e.getMessage());
        } finally {
            fileHandler.close();
        }
    }
}
