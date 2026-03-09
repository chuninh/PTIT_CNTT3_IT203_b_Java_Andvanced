package ss1;

public class bai4 {
    public static void saveToFile() throws Exception {
        System.out.println("Đang lưu dữ liệu...");
        throw new Exception("Lỗi khi lưu dữ liệu!");
    }
    public static void processUserData() throws Exception {
        System.out.println("Đang xử lý dữ liệu người dùng");
        saveToFile();
    }
    public static void main(String[] args) {

        try {
            processUserData();
        } catch (Exception e) {
            System.out.println("Đã xảy ra lỗi: " + e.getMessage());
        }

        System.out.println("Chương trình vẫn tiếp tục chạy...");
    }
}