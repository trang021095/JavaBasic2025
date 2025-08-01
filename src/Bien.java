public class Bien {
    String address = "Can Tho"; // Đây là biến toan cục
    static String phone = "0987678765";// Đây là biến static


    // Hàm (Phương thức) thứ nhất
    public void sayHello() {
        int n = 10;                 // Đây là biến local
        System.out.println("Gia tri cua n la: " + n);
        System.out.println(address);
    }

    //Hàm thứ 2
    public void getInfo() {
        System.out.println(address);
    }


    public static void main(String[] args) {

        // cách thức để gọi một thành phần trong 1 class vào hàm bất kỳ
        Bien bien = new Bien();
        System.out.println(bien.address);
        //Khai báo biến

        int number1 = 123456;
        int number2 = 756;

        String name = "Trang";
        String name1 = "Linh";

        //in giá trị của biến

        System.out.println(number1);
        System.out.println(number2);
        System.out.println(name);
        System.out.println(name1);
        //System.out.println(address);
        System.out.println(phone);

    }
}
