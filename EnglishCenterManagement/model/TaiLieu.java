package model;

public class TaiLieu {
    private String ten;
    private String loai;
    private String lopApDung;

    public TaiLieu(String ten, String loai, String lopApDung) {
        this.ten = ten;
        this.loai = loai;
        this.lopApDung = lopApDung;
    }

    @Override
    public String toString() {
        return ten + " (" + loai + ") - Áp dụng cho lớp: " + lopApDung;
    }
}
