package learning.phase1.week3.day12.src;

/**
 * Demonstrates throwing and catching a custom checked exception.
 */
public class CustomExceptionDemo {
    public static void main(String[] args) {
        try {
            validateScore(120);
        } catch (InvalidScoreException ex) {
            System.out.println("Validation failed: " + ex.getMessage());
        }
    }

    public static void validateScore(int score) throws InvalidScoreException {
        if (score < 0 || score > 100) {
            throw new InvalidScoreException("Score must be between 0 and 100");
        }
    }
}

class InvalidScoreException extends Exception {
    InvalidScoreException(String message) {
        super(message);
    }
}
