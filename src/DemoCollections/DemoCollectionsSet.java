package DemoCollections;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class DemoCollectionsSet {
    public static void main(String[] args) {

        //Khai báo kiểu dữ liệu SET
        //Không lưu được dữ liệu trùng lặp
        Set<String> menu = new HashSet<>();

        //Thêm dữ liệu
        menu.add("Dashboard");
        menu.add("Customer");
        menu.add("Task");
        menu.add("Sales");
        menu.add("Project");
        menu.add("Project");


        System.out.println(menu.contains("Task"));
        menu.remove("Sales");
        System.out.println(menu.size());

        System.out.println("Các phần tử của SET");
        System.out.println("\t " + menu + "\n");

        System.out.println("\n=======");

        //Duyệt giá trị trong SET

        //cách 1:  Show set through Iterator
        Iterator<String> itr = menu.iterator();// Kiểm tra, hashnext kế tiếp còn không còn thì đi không thì thôi
        while (itr.hasNext()) {
            System.out.print(itr.next() + ", ");
        }

        System.out.println("\n=======");

        //Cách 2: Show set through for-each
        for (String obj : menu) {
            System.out.println(obj);
        }

    }
}
