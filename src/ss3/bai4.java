package ss3;

import java.util.*;
import java.util.stream.Collectors;

record User2(String username, String email) {}
public class bai4 {
    public static void main(String[] args) {
        List<User2> users = List.of(
                new User2("alice", "alice@gmail.com"),
                new User2("bob", "bob@yahoo.com"),
                new User2("alice", "alice2@gmail.com"),
                new User2("charlie", "charlie@gmail.com")
        );
        List<User2> uniqueUsers = new ArrayList<>(
                users.stream()
                        .collect(Collectors.toMap(
                                User2::username,
                                u -> u,
                                (u1, u2) -> u1
                        ))
                        .values()
        );
        uniqueUsers.forEach(System.out::println);
    }
}