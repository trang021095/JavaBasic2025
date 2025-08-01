public class SwitchCase2 {
    public static void main(String[] args) {


        String browser = "    Firefox   ";

        //Hàm toLowerCase() dùng chuyển chuỗi về chữ thường
        //Hàm toUpperCase() dùng chuyển chuỗi về chữ in
        //Hàm trim() dùng cắt khoảng trắng 2 đầu của chuỗi

        switch (browser.toLowerCase().trim()){
            case "Chrome":
                System.out.println("Chạy test với trình duyệt chrome");
            case "edge":
                System.out.println("Chạy test với trình duyệt edge");
                break;
            case "firefox":
                System.out.println("Chạy test với trình duyệt firefox");
            default:
                System.out.println("Chạy test với trình duyệt chrome mặc định");
                break;
        }
    }
}
// So sánh chính xác
// 1 điều kiện đầu vào nhưng có nhiều điều kiện đầu ra
// Không giới hạn case
//Không có break thì: nếu chưa có case thỏa man thì sẽ bỏ qua, còn đã có case thỏa mãn thì sẽ thực hện in hết các case tếp theo mà không cần check case