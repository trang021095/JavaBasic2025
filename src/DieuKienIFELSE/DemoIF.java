package DieuKienIFELSE;

public class DemoIF {
    public static void main(String[] args) {

        int age = 20;
        String address = "Can Tho";
        String header = "Login CMS Page";

        //So sánh bằng trong chuỗi dùng hàm equals()
        //So Sánh bằng trong số thì dùng ==

        if (age == 18 && address.equals("Can Tho"))
        {
            System.out.println("Được đi NVQQS");
        }

        //So sánh chứa trong chuỗi dùng hàm contains()

        if (header.contains("Login"))
        {
            System.out.println("Đã đến được trang Login");
        }
    }
}
// Mệnh đề IF chỉ thực thi khi điều kiện đúng