package com.mycompany.tugaspbo2_1;

public class MainApp {
    public static void main(String[] args) {

        Mahasiswa mhs1 = new Mahasiswa();
        Mahasiswa mhs2 = new Mahasiswa("Andhika", 20, "Sistem Informasi");

        mhs1.tampilData();
        System.out.println(mhs1.cekKategoriUmur());

        System.out.println();

        mhs2.tampilData();
        System.out.println(mhs2.cekKategoriUmur());
    }
}