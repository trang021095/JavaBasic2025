package StaticJava;

public class LoginPage {

    //Cách gọi hàm chung ở 1 class khác
    public static void main(String[] args) {
        WebUI.openURL("https://crm.anhtester.com/admin/authentication");
        WebUI.setText("admin@example.com");
        WebUI.setText("123456");
        WebUI.clickElement("Login button");

    }

    //Cách gọi biến chung ở 1 class khác
//    public static void main(String[] args) {
//        WebUI.openURL(WebUI.url);
//        WebUI.setText(WebUI.email);
//        WebUI.setText(WebUI.password);
//        WebUI.clickElement("Login button");
//    }
}
