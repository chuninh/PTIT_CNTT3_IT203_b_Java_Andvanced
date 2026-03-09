package ss1;
import java.util.Scanner;

public class bai6 {
    static class InvalidAgeException extends Exception {
        public InvalidAgeException(String msg) {
            super(msg);
        }
    }

    static class Logger {
        public static void logError(String message) {
            System.out.println("[ERROR] " + message);
        }
    }
    static class User {
        private String name;
        private int age;
        public void setName(String name) {
            this.name = name;
        }
        public void setAge(int age) throws InvalidAgeException {
            if (age < 0) {
                throw new InvalidAgeException("Tuổi không thể âm!");
            }
            this.age = age;
        }
        public void printUser() {
            if (name != null) {
                System.out.println("Tên: " + name);
            } else {
                System.out.println("Tên chưa được nhập.");
            }
            System.out.println("Tuổi: " + age);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        User user = new User();
        try {
            System.out.print("Nhập tên: ");
            String name = sc.nextLine();
            user.setName(name);
            System.out.print("Nhập năm sinh: ");
            String input = sc.nextLine();

            int year = Integer.parseInt(input);
            int age = 2026 - year;
            user.setAge(age);
            user.printUser();
            System.out.print("Nhập tổng số người: ");
            int total = sc.nextInt();
            System.out.print("Nhập số nhóm: ");
            int groups = sc.nextInt();
            int result = total / groups;
            System.out.println("Mỗi nhóm có: " + result + " người");
        }

        catch (NumberFormatException e) {
            Logger.logError("Năm sinh phải là số.");
        }
        catch (InvalidAgeException e) {
            Logger.logError(e.getMessage());
        }
        catch (ArithmeticException e) {
            Logger.logError("Không thể chia cho 0.");
        }
        finally {
            sc.close();
            System.out.println("Thực hiện dọn dẹp tài nguyên trong finally...");
        }
        System.out.println("Chương trình kết thúc.");
    }
}