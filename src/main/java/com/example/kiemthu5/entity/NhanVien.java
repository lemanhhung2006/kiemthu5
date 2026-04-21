package com.example.kiemthu5.entity;

public class NhanVien {
    private String maNV;
    private String tenNV;
    private int tuoi;
    private float luong;
    private int soNamLamViec;
    private String phongBan;

    public NhanVien() {
    }
    public NhanVien(String maNV,String tenNV ,int tuoi ,float luong , int soNamLamViec,String phongBan ){
        this.maNV = maNV;
        this.tenNV = tenNV;
        this.tuoi = tuoi;
        this.luong = luong;
        this.soNamLamViec = soNamLamViec;
        this.phongBan = phongBan;

        setMaNV(maNV);
        setTenNV(tenNV);
        setTuoi((tuoi));
        setLuong(luong);
        setSoNamLamViec(soNamLamViec);
        setPhongBan(phongBan);
    }

    public String getMaNV() {
        return maNV;
    }

    public void setMaNV(String maNV) {
        if (maNV == null ){
            throw new IllegalArgumentException("ma khong duoc trong");
        }

        this.maNV = maNV;
    }

    public String getTenNV() {
        return tenNV;
    }

    public void setTenNV(String tenNV) {
        if (tenNV == null ){
            throw new IllegalArgumentException("ten khong duoc trong");
        }
        this.tenNV = tenNV;
    }

    public int getTuoi() {
        return tuoi;
    }

    public void setTuoi(int tuoi) {
        if ( tuoi < 0 ){
            throw new IllegalArgumentException("tuoi khong duoc trong");
        }
        this.tuoi = tuoi;
    }

    public float getLuong() {
        return luong;
    }

    public void setLuong(float luong) {
        if (luong < 0  ){
            throw new IllegalArgumentException("luong khong duoc trong");
        }
        this.luong = luong;
    }

    public int getSoNamLamViec() {
        return soNamLamViec;
    }

    public void setSoNamLamViec(int soNamLamViec) {
        if (soNamLamViec < 8  ){
            throw new IllegalArgumentException("ma khong duoc trong");
        }
        this.soNamLamViec = soNamLamViec;
    }

    public String getPhongBan() {
        return phongBan;
    }

    public void setPhongBan(String phongBan) {
        if (phongBan == null ){
            throw new IllegalArgumentException("ma khong duoc trong");
        }
        this.phongBan = phongBan;
    }
}
