package model;

import java.text.NumberFormat;
import java.util.Locale;

public class ThanhToan {
    private HocVien hocVien;
    private double soTien;
    private String phuongThuc;

    public ThanhToan(HocVien hocVien, double soTien, String phuongThuc) {
        this.hocVien = hocVien;
        this.soTien = soTien;
        this.phuongThuc = phuongThuc;
    }

    @Override
    public String toString() {
        NumberFormat nf = NumberFormat.getCurrencyInstance(new Locale("vi", "VN"));
        return "Thanh toán: " + nf.format(soTien) + " - HV: " + hocVien.getHoTen() + " - PT: " + phuongThuc;
    }
}
