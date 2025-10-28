package learning.phase1.week3.day15.src;

import java.util.Optional;

/**
 * Demonstrates safe handling of nullable values using Optional.
 */
public class OptionalDemo {
    public static void main(String[] args) {
        Optional<String> nickname = findNickname("alex");
        nickname.ifPresentOrElse(
                value -> System.out.println("Nickname: " + value),
                () -> System.out.println("No nickname found")
        );
    }

    public static Optional<String> findNickname(String user) {
        if ("alex".equalsIgnoreCase(user)) {
            return Optional.of("Ace");
        }
        return Optional.empty();
    }
}
