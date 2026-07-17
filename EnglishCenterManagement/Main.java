import model.*;
import view.MainFrame;
import java.util.Calendar;

public class Main {
    public static void main(String[] args) {
        GiaoVien gv = new GiaoVien("Thầy Nam", 35, "Hà Nội", "Tiếng Anh", "Thứ 2-4-6");
        HocVien hv = new HocVien("Huynh", 20, "Hà Nội", "A1", "TOEIC");

        LopHoc lop = new LopHoc("A1", gv);
        lop.themHocVien(hv);

        GoiHoc g = new GoiHoc("TOEIC 500+", 30, 2500000);
