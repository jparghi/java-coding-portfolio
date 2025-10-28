package learning.phase1.week3.day15.src;

import java.util.Optional;

/**
 * Buggy Optional usage calling get without checking presence.
 */
public class OptionalDemoBug {
    public static void main(String[] args) {
        Optional<String> nickname = findNickname("jordan");
        System.out.println("Nickname: " + nickname.get());
    }

    public static Optional<String> findNickname(String user) {
        if ("alex".equalsIgnoreCase(user)) {
            return Optional.of("Ace");
        }
        return Optional.empty();
    }
}
