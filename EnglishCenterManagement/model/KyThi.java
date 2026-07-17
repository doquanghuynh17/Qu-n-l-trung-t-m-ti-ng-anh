package model;

import java.util.ArrayList;
import java.util.Calendar;

public class KyThi {
    private String tenKyThi;
    private Calendar ngayThi;
    private ArrayList<HocVien> dsHocVien;

    public KyThi(String tenKyThi, Calendar ngayThi) {
        this.tenKyThi = tenKyThi;
        this.ngayThi = ngayThi;
        dsHocVien = new ArrayList<>();
    }

    public void themHocVien(HocVien hv) {
        dsHocVien.add(hv);
    }

    @Override
    public String toString() {
        return tenKyThi + " - Ngày: " + ngayThi.getTime() + " - Số HV: " + dsHocVien.size();
    }
}
