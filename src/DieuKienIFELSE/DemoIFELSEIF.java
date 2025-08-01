package DieuKienIFELSE;

public class DemoIFELSEIF {
    public static void main(String[] args) {
        
        double dth = 3;


        if (dth > 10 || dth < 0){
            System.out.println("Không hợp lệ");
        } else {

            if (dth >= 8 && dth <= 10) {
                System.out.println("Giỏi");
            } else if (dth < 8 && dth >= 6.5) {
                System.out.println("Khá");
            } else if (dth < 6.5 && dth > 5) {
                System.out.println("Trung bình");
            } else if (dth < 5 && dth > 3.5) {
                System.out.println("Yếu");
            } else {
                System.out.println("Ở lại lớp");
            }

        }
    }
}
