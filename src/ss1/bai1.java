package ss1;

import java.util.Scanner;

public class bai1 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Nhập năm sinh của bạn: ");
            String input = scanner.nextLine();

            int namSinh = Integer.parseInt(input);

            int namHienTai = 2026;
            int tuoi = namHienTai - namSinh;

            System.out.println("Tuổi của bạn là: " + tuoi);

        } catch (NumberFormatException e) {
            System.out.println("Lỗi: Bạn phải nhập năm sinh bằng số");

        } finally {
            scanner.close();
            System.out.println("Thực hiện dọn dẹp tài nguyên trong finally");
        }
    }
}
 