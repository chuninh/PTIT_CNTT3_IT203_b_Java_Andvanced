package ss2;

@FunctionalInterface
interface UserProcessor {
    String process(Userss u);
}

class Userss {
    private String username;
    public Userss(String username) {
        this.username = username;
    }
    public String getUsername() {
        return username;
    }
}

class UserUtils {
    public static String convertToUpperCase(Userss u) {
        return u.getUsername().toUpperCase();
    }
}

public class bai6 {
    public static void main(String[] args) {
        Userss user = new Userss("ninh");
        UserProcessor processor = UserUtils::convertToUpperCase;
        String result = processor.process(user);
        System.out.println(result);
    }
}