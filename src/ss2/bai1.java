package ss2;
import java.util.function.Predicate;
import java.util.function.Function;
import java.util.function.Consumer;
import java.util.function.Supplier;

class User {
    private String username;
    private String password;
    private String role;
    public User(String username, String password, String role) {
        this.username = username;
        this.password = password;
        this.role = role;
    }
    public String getUsername() {
        return username;
    }
    public String getRole() {
        return role;
    }
    @Override
    public String toString() {
        return "User{" +
                "username='" + username + '\'' +
                ", role='" + role + '\'' +
                '}';
    }
}

public class bai1 {
    public static void main(String[] args) {
        User user = new User("admin01", "123456", "ADMIN");

        Predicate<User> isAdmin = u -> u.getRole().equals("ADMIN");
        System.out.println("Is Admin: " + isAdmin.test(user));

        Function<User, String> getUsername = u -> u.getUsername();
        System.out.println("Username: " + getUsername.apply(user));

        Consumer<User> printUser = u -> System.out.println("User info: " + u);
        printUser.accept(user);
        Supplier<User> createDefaultUser = () -> new User("guest", "0000", "USER");
        User newUser = createDefaultUser.get();
        System.out.println("New User: " + newUser);
    }
}