public class XuLyChuoi {
    public static void main(String[] args) {


        String s1 = "Lorem ipsum dolor sit amet consectetur adipiscing elit.";
        String s2 = " In id cursus mi pretium tellus duis convallis";

        //Chuỗi bắt đầu từ 0, tính khoảng trắng là 1 ký tự
        //Cắt chuỗi
        System.out.println(s1.substring(10));
        System.out.println(s1.substring(5,10));


        //Ghép chuỗi
        System.out.println(s1 + " " + s2);

        //Chuển kiểu in hoa thường
        System.out.println(s2.toLowerCase()); //chữ thường
        System.out.println(s2.toUpperCase()); //Chữ in hoa

        //Xóa ký tự khoảng trắng 2 đầu
        String s3 = " Test Automation ";
        System.out.println(s3.trim());

        //Độ dài chuỗi
        System.out.println( "Độ dài chuỗi: " + s2.length());

        //Tìm kiếm ký tự
        System.out.println(s1.charAt(10));

        //Tìm kiếm vị trí của ký tự
        System.out.println(s1.indexOf("m"));

        //So sánh chuỗi
        // + So sánh bằng
        String s4  = "Test Automation";
        String s5  = "test automation";
        System.out.println(s4.equals(s5));

        //+ So sánh chứa
        System.out.println(s4.contains("Automation123"));

        // + So sánh bỏ qua hoa thường
        System.out.println(s4.equalsIgnoreCase(s5));


    }
}
