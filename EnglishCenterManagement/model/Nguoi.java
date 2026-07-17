package model;

public class Nguoi {
    protected String hoTen;
    protected int tuoi;
    protected String diaChi;

    public Nguoi(String hoTen, int tuoi, String diaChi) {
        this.hoTen = hoTen;
        this.tuoi = tuoi;
        this.diaChi = diaChi;
    }

    public String getHoTen() { return hoTen; }
    public int getTuoi() { return tuoi; }
    public String getDiaChi() { return diaChi; }

    @Override
    public String toString() {
        return hoTen + " - " + tuoi + " tuổi - " + diaChi;
    }
}
