package VongLapFOR;

public class DemoForDonGian {
    public static void main(String[] args) {

        for (int i = 0; i <= 50; i+=2){
            System.out.println("Xin chào " + i);

            if (i == 20){
                break;//thoát khỏi vòng lặp for
            }
        }

        //Dùng trong test automation check menu
//        for (int i = 1; i <= 14; i++){
//            if (mennu.get(i).equals("Dashboard")){
//                System.out.println("Đến được trang Dashboard");
//                break; //thoát khỏi vòng lặp
//            }
//        }
    }
}
// (int i = 0; i <= 50; i++) => Chạy bắt đầu từ mấy; kết thúc khi nào; bước nhảy là bao nhiêu)