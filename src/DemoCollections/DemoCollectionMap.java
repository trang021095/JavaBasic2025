package DemoCollections;

import java.util.HashMap;
import java.util.Map;

public class DemoCollectionMap {
    public static void main(String[] args) {

        //Khai báo kiểu dữ liệu SET
        //Không lưu được 2 key trùng lặp

        Map<String, String> map1 = new HashMap<>();
        Map<Integer, Double> map2 = new HashMap<>();

        //Thêm dữ liệu
        map1.put("language", "Java");
        map1.put("framework", "TestNG");
        map1.put("Library", "Selenium");

        map2.put(1, 111D);
        map2.put(2, 222D);

        System.out.println("Map 1: " + map1);
        System.out.println("Map 2: " + map2);

        //update value
        map1.put("framework", "Playwright");

        System.out.println(map1.containsKey("language1"));
        System.out.println(map1.containsValue("Java"));
        map1.remove("Library");

        //Duyệt kiểu dữ liệu map
        //Get hết giá trị của key và value
        for (Map.Entry<String, String> entry : map1.entrySet()) {
            System.out.println(entry.getKey() + ":" + entry.getValue());
        }
        for (Map.Entry<Integer, Double> entry : map2.entrySet()) {
            System.out.println(entry.getKey() + ":" + entry.getValue());
        }
    }
}
