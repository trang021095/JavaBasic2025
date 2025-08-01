public class ToanTu {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;
        int c = 5;
        double d,e,f;
        d = e = f = 1000;


        //Toán  tử số học
        System.out.println(a%b);
        System.out.println(a/b);
        System.out.println("a/b =" + a/b); // dấu  + để cộng chuỗi
        System.out.println(a++); // a= a+1
        System.out.println(a); // in ra giá trị của a khi đã ++ => a = 11
        System.out.println("a = " + (a +=5)); // a = a + 5


        //Toan tử so sánh và logic
        System.out.println("So sánh a > b: " + (a>b));
        System.out.println((a > b) && (b > c)); // a > b false nên là false
        System.out.println((a > b) || (b > c));

        System.out.println(((a < b) && (b > c)) || ((a < b) && (a < c)));
        System.out.println(((a < b) && (b > c)) || ((a == b) && (a != c)));
    }
}
