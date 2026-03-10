package ss3;

import java.util.*;

record User1(String username, String email) {}
class UserRepository {
    List<User1> users = List.of(
            new User1("alice", "alice@gmail.com"),
            new User1("bob", "bob@yahoo.com"),
            new User1("charlie", "charlie@gmail.com")
    );

    Optional<User1> findUserByUsername(String username) {
        return users.stream()
                .filter(u -> u.username().equals(username))
                .findFirst();
    }
}

public class bai3 {
    public static void main(String[] args) {
        UserRepository repo = new UserRepository();
        Optional<User1> userOpt = repo.findUserByUsername("alice");
        userOpt.ifPresent(u -> System.out.println("Welcome " + u.username()));
        String result = userOpt
                .map(User1::username)
                .orElse("Guest login");

        if (!userOpt.isPresent()) {
            System.out.println(result);
        }
    }
}
