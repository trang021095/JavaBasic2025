package VongLapFOR;

public class DemoForCaiTien {
    public static void main(String[] args) {
        int arr[] = { 40, 50, 12, 23, 44, 56, 78 };

        //for cải tiến
        for (int i : arr) {
            System.out.println(i);
        }

        //for đơn giản
        for (int i = 0; i < 7 ; i++){
            System.out.println(arr[i]);
        }

        //for chuỗi
        String menu[] = {"Dashboard", "Customer", "Project", "Task"};
        for (String menuName : menu) {
            System.out.println(menuName);
        }
    }
}

