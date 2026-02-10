package model;

public class MatBang {
    private int id;
    private String ten;
    private double dienTich;
    private double gia;

    public MatBang() {
    }

    public MatBang(int id, String ten, double dienTich, double gia) {
        this.id = id;
        this.ten = ten;
        this.dienTich = dienTich;
        this.gia = gia;
    }

    public int getId() {
        return id;
    }

    public String getTen() {
        return ten;
    }

    public double getDienTich() {
        return dienTich;
    }

    public double getGia() {
        return gia;
    }
}
