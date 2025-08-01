package DemoCollections;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class DemoCollectionArrayList {
    public static void main(String[] args) {


        //Khai báo kiểu dữ liệu ArrayList
        //Được phép lưu nhiều giá trị trùng lặp
        List<String> menu = new ArrayList<>();

        //ArrayList<String> menu2 = new ArrayList<>();

        // Thêm dữ liệu
        menu.add("Dashboard");
        menu.add("Customer");
        menu.add("Task");
        menu.add("Sales");
        menu.add("Customer");
        menu.add("Project");
        menu.add("Project");



        //Xóa dữ liệu
        menu.remove(2);

        //Cập nhật dữ liệu
        menu.add(2, "Task123");
        menu.set(4, "Report");


        //Get giá trị theo chỉ mục
        //Vị trí bắt đầu bằng 0
        System.out.println(menu.get(4));


        //Kiểm tra dữ liệu
        System.out.println(menu.contains("Dashboard"));



        System.out.println("\n=======");
        //Duyệt dữ liệu kiểu ArrayList

        for (int i = 0; i< menu.size();i++) {
            System.out.println(menu.get(i));
        }
        System.out.println("\n=======");

        //dùng for cải tiến
        int j = 0;
        for (String value : menu){
            System.out.println(menu.get(j));
            j ++;
        }


        System.out.println("\n****************************");

        List<String> menu2 = new ArrayList<>();
        menu2.addAll(menu);//Thêm nguyên bộ data trong menu vào menu2

        for (int i = 0; i < menu2.size(); i++) {
            System.out.println(menu2.get(i));
        }



    }
}
