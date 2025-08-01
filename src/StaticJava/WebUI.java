package StaticJava;

public class WebUI {

    //Khai báo biến chung

    public static String url = "https://crm.anhtester.com/admin/authentication";
    public static String email = "admin@example.com";
    public static String password = "123456";


    //Khai báo hàm chung

    public static void openURL(String url){
        System.out.println(url);
    }

    public static void clickElement(String elementName){
        System.out.println("Click element: " + elementName);
    }

    public static void setText(String text){
        System.out.println("Set text: " + text);
    }

    public static String getElementText(String elementName){
        return "text";
    }

    //Cách gọi hàm chung
    public static void main(String[] args) {
        openURL("https://crm.anhtester.com/admin/authentication");
        setText("admin@example.com");
        setText("123456");
        clickElement("Login button");
    }

    //Cách gọi biến chung
//    public static void main(String[] args) {
//        openURL(url);
//        setText(email);
//        setText(password);
//        clickElement("Login button");
//    }

}
