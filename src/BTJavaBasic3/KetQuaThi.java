package BTJavaBasic3;

public class KetQuaThi {
    public static void main(String[] args) {
        int diemToan = 6;
        double diemVan = 5.5;
        int diemAnh = 5;
        double dtb = (diemToan + diemAnh + diemVan)/3.0;
        System.out.println("Điểm trung bình = " + dtb);


        if ((diemToan >10 || diemToan <0) || (diemVan > 10 || diemVan < 0) || (diemAnh > 10 || diemAnh < 0)){
            System.out.println("Không Hợp lệ");
        } else {
            
            if ((diemToan >= 5 && diemAnh >= 5 && diemVan >= 5) && (dtb >= 6.5)){
                System.out.println("Đậu");
            } else if (diemToan < 5 || diemAnh < 5 || diemVan < 5 ) {
                System.out.println("Trượt vì có môn dưới điểm liệt");
            } else {
                System.out.println("Trượt vì điểm trung bình thấp");
            }
        }

    }
}
