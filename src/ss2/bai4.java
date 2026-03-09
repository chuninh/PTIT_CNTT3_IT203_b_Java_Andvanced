package ss2;

import java.util.*;
import java.util.function.*;

class Users {
    private String username;
    public Users() {
        this.username = "guest";
    }
    public Users(String username) {
        this.username = username;
    }
    public String getUsername() {
        return username;
    }
}

public class bai4 {
    public static void main(String[] args) {
        List<Users> users = Arrays.asList(
                new Users("Ninh"),
                new Users("An"),
                new Users("Minh")
        );
        Function<Users, String> getUsername = Users::getUsername;
        Consumer<String> print = System.out::println;
        Supplier<Users> createUser = Users::new;
        users.stream()
                .map(getUsername)
                .forEach(print);

        Users newUser = createUser.get();
        System.out.println("New user: " + newUser.getUsername());
    }
}