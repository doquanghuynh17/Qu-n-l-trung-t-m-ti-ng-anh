package model;

import java.text.NumberFormat;
import java.util.Locale;

public class GoiHoc {
    private String tenGoi;
    private int thoiLuong;
    private double hocPhi;

    public GoiHoc(String tenGoi, int thoiLuong, double hocPhi) {
        this.tenGoi = tenGoi;
        this.thoiLuong = thoiLuong;
        this.hocPhi = hocPhi;
    }

    @Override
    public String toString() {
        NumberFormat nf = NumberFormat.getCurrencyInstance(new Locale("vi", "VN"));
        return tenGoi + " - " + thoiLuong + " buổi - Học phí: " + nf.format(hocPhi);
    }
}
