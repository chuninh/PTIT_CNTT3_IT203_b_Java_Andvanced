package ss3;

import java.util.List;

record Users(String username, String email) {}

public class bai2 {
    public static void main(String[] args) {

        List<Users> users = List.of(
                new Users("alice", "alice@gmail.com"),
                new Users("bob", "bob@yahoo.com"),
                new Users("charlie", "charlie@gmail.com")
        );

        users.stream()
                .filter(u -> u.email().endsWith("@gmail.com"))
                .forEach(u -> System.out.println(u.username()));
    }
}