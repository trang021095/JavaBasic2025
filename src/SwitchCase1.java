public class SwitchCase1 {
    public static void main(String[] args) {
        int number = 20;

        switch (number) {
            case 10:
                System.out.println("10");
                break; //Thoát khỏi vòng Swich (nếu đúng thì sẽ thoát và không kiểm tra case tiếp)
            case 20:
                System.out.println("20");
                break;
            case 30:
                System.out.println("30");
                break;
            default:
                System.out.println("Not in 10, 20 or 30");
        }

        String browser = "Chrome";

        switch (browser){
            case "Chrome":
                System.out.println("Chạy test với trình duyệt chrome.");
                break;
            case "edge":
                System.out.println("Chạy test với trình duyệt edge.");
                break;
            case "firefox":
                System.out.println("Chạy test với trình duyệt firefox.");
                break;
            default:
                System.out.println("Chạy test với trình duyệt chrome mặc định.");
                break;
        }
    }
}
// So sánh chính xác
// 1 điều kiện đầu vào nhưng có nhiều điều kiện đầu ra
// Không giới hạn case