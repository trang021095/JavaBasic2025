package BTJavaBasic3;

import java.util.HashMap;

public class HWToanTu {
    int a = 50; //kiểu số nguyên. default = 0. Giá trị từ -2,147,483,648 đến 2,147,483,647
    int b = 10;
    double c = 2; //Kiểu số thực. Default = 0.0D
    float d = -2.5F; //Kiểu số thực.default = 0.0F
    long e = 40; //Kiểu số nguyên. Default = 0L
    short f = -25; //Kiểu số nguyên. default = 0. Giá trị từ -32768 đến 32767
    char g = 1; //Kiểu ký tự hoặc số nguyên không âm

    public static void main(String[] args) {
        HWToanTu bien = new HWToanTu();

        //Toán tử số học
        System.out.println("a + b = " + (bien.a + bien.b));
        System.out.println("c * d = " + (bien.c * bien.d));
        System.out.println("e / b = " + (bien.e / bien.b));
        System.out.println("e % b = " + (bien.e % bien.b));
        //System.out.println(bien.g++);
       // System.out.println(bien.g);
        System.out.println(bien.f += 2);
        System.out.println(bien.f++);
        System.out.println(bien.f);
        System.out.println(bien.a--);
        System.out.println(bien.a);
        System.out.println(bien.b *= 2);
        System.out.println(bien.c /= 1);

        //Toán tử quan hệ

        System.out.println("so sánh a > b = " + (bien.a > bien.b));
        System.out.println(((bien.a > bien.b) && (bien.b < bien.c)) || ((bien.a < bien.b) && (bien.a < bien.c)));
        System.out.println(((bien.a > bien.b) && (bien.b > bien.c)) || ((bien.a == bien.b) && (bien.a != bien.c)));


    }
}
