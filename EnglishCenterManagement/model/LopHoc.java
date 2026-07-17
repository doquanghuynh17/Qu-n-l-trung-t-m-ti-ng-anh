package model;

import java.util.ArrayList;

public class LopHoc {
    private String maLop;
    private GiaoVien giaoVien;
    private ArrayList<HocVien> dsHocVien;

    public LopHoc(String maLop, GiaoVien giaoVien) {
        this.maLop = maLop;
        this.giaoVien = giaoVien;
        dsHocVien = new ArrayList<>();
    }

    public void themHocVien(HocVien hv) {
        dsHocVien.add(hv);
    }

    @Override
    public String toString() {
        return "Lớp " + maLop + " - GV: " + giaoVien.getHoTen() + " - Số HV: " + dsHocVien.size();
    }
}
