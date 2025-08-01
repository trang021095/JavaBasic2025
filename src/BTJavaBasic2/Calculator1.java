package BTJavaBasic2;

public class Calculator1 {
    int a = 10;
    int b = 20;
    float c = -2.5F;
    float d = 5.5F;

    public static void main(String[] args) {
        Calculator1 bien = new Calculator1(); // Cách khai báo biến không nằm trong hàm static
        System.out.println("a + b = " + (bien.a + bien.b));
        System.out.println("c * d = " + (bien.c + bien.d));
    }
}
