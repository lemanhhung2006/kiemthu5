package com.example.kiemthu5.service;

import com.example.kiemthu5.entity.NhanVien;

import java.util.ArrayList;
import java.util.List;

public class NhanVienService {
    private List<NhanVien> nhanViens = new ArrayList<>();

    public void addNhanVien(NhanVien nhanVien){
        if (nhanVien == null){
            throw new IllegalArgumentException("can not be nhan vien");
        }
        nhanViens.add(nhanVien);
    }
    public void updateNhanVien(NhanVien nhanVien){
        if (nhanVien == null){
            throw new IllegalArgumentException("can not be nhan vien");
        }
        for (int i = 0 ; i < nhanViens.size();++i){
            if (nhanViens.get(i).getMaNV() == nhanVien.getMaNV()){
                nhanViens.set(i , nhanVien);
                return;
            }
        }
        throw new IllegalArgumentException("Nhan vien with id " + nhanVien.getMaNV()+ "does not exits");
    }
    public List<NhanVien> getNhanVienByMa(String ma){
        for (NhanVien nv : nhanViens){
            if (nv.getMaNV() == ma){
                return nhanViens;
            }

        }
        return null;
    }
    public boolean deleteNhanVien(String ma ){
        for (int i = 0; i < nhanViens.size();++i ){
            if (nhanViens.get(i).getMaNV() == ma){
                nhanViens.remove(i);
                return  true;
            }
        }
        return false;
    }
    public List<NhanVien> getAllNhanVien(){
        return nhanViens;
    }
}
