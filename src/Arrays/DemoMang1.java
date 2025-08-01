package Arrays;

public class DemoMang1 {
    public static void main(String[] args) {

        //Khai báo mảng rỗng, chưa mang giá trị
        int number1[] = new int[6];


        //Gán giá trị cho mảng
        number1[0] = 40;
        number1[1] = 20;
        number1[2] = 3;
        number1[3] = 5;
        number1[4] = 10;
        number1[5] = 50;

        System.out.println("Độ dài mảng: " + number1.length);

        System.out.println(number1[4]);// truy xuất giá trị phần tử mảng thủ công

        System.out.println("=================");

        //Duyệt mảng để lấy giá trị ra  - dùng for

        for (int i = 0; i < number1.length; i++){
            System.out.println(number1[i]);
        }
        System.out.println("=================");

        for (int i = 2; i < 6; i++){
            System.out.println(number1[i]);
        }

        System.out.println("=================");

        //Dùng for cải tiến
        for (int number : number1){
            System.out.println(number);
        }

    }
}
// Mảng có thể lưu được nhiều phần tử CÙNG KIỂU DỮ LIỆU vào trong 1 biến giá trị (có thứ tự)
//Mảng 1 chiều: có 3 kiểu khai báo:  datatype[] arr; datatype  []arr; datatype arr[];
//khởi tạo mảng 1 chiều: datatype <tên mảng>[] = new datatype[size];