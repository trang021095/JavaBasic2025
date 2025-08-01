public class PhuongThuc {

    public double sum;
    public double res;


    // Hàm KHÔNG trả về kết quả
    public  void cong2So(){
        int a =5;
        int b = 10;
        sum = a+b;
        System.out.println(sum);
    } //public: Khai báo ra thằng nao dùng cũng được


    //Hàm CÓ tham số đối với hàm không trả về kq
    public void cong2So(int number1, int number2){

        System.out.println(number1 + number2);
    }


    public void loginCRM(){
        System.out.println("Navigate to URL");
        System.out.println("Enter email and password");
        System.out.println("Click Login button");
        System.out.println("Veryfy login success");
    }

    public void addNewCustomer(){
        //code auto để add new 1 customer
    }


    //Hàm CÓ trả về kết quả
    public double nhan2So(){
        int a = 5;
        int b = 10;
        res = a * b;
        System.out.println(res);
        return res;
    }// => khi in nếu trong hàm chưa có System.out.println(res) thì ở hàm static cần phải có System.out.println()


    //Hàm có tham số đô với hàm có tr về kq
    public long nhan3So(int a, int b, int c){

        return a * b * c;
    }

    public static void main(String[] args) {
        PhuongThuc phuongThuc = new PhuongThuc();
        phuongThuc.cong2So();
        phuongThuc.nhan2So(); // chạy được khi trong hàm nhan2So đã có câu lệnh System.out.println(res)
        phuongThuc.cong2So(20,50);
        phuongThuc.cong2So(90,500);
        System.out.println(phuongThuc.nhan3So(2,5,10) / 5);
        System.out.println(phuongThuc.nhan2So() + 10); // chạy được khi trong hàm nhan2So không cần có câu lệnh System.out.println(res)


        phuongThuc.loginCRM();
    }
}
