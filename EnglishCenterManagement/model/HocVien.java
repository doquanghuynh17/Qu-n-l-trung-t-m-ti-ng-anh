package model;

public class HocVien extends Nguoi {
    private String lopHoc;
    private String goiHoc;

    public HocVien(String hoTen, int tuoi, String diaChi, String lopHoc, String goiHoc) {
        super(hoTen, tuoi, diaChi);
        this.lopHoc = lopHoc;
        this.goiHoc = goiHoc;
    }

    @Override
    public String toString() {
        return super.toString() + " - Lớp: " + lopHoc + " - Gói: " + goiHoc;
    }
}
