package model;

public class GiaoVien extends Nguoi {
    private String monDay;
    private String lichDay;

    public GiaoVien(String hoTen, int tuoi, String diaChi, String monDay, String lichDay) {
        super(hoTen, tuoi, diaChi);
        this.monDay = monDay;
        this.lichDay = lichDay;
    }

    @Override
    public String toString() {
        return super.toString() + " - Môn: " + monDay + " - Lịch: " + lichDay;
    }
}
