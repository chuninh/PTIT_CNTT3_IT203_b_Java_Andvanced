package ss3;
import java.util.*;

record User3(String username, String email) {}
public class bai5 {
    public static void main(String[] args) {
        List<User3> users = List.of(
                new User3("alexander", "a@gmail.com"),
                new User3("bob", "b@gmail.com"),
                new User3("charlotte", "c@gmail.com"),
                new User3("benjamin", "d@gmail.com"),
                new User3("tom", "t@gmail.com")
        );
        users.stream()
                .sorted(Comparator.comparingInt((User3 u) -> u.username().length()).reversed())
                .limit(3)
                .forEach(u -> System.out.println(u.username()));
    }
}