package com.mycompany.tugaspbo2_1;

public class Mahasiswa {
    String nama;
    int umur;
    String jurusan;

    public Mahasiswa() {
        nama = "Zulfanie";
        umur = 21;
        jurusan = "teknik lingkungan";
    }

    public Mahasiswa(String nama, int umur, String jurusan) {
        this.nama = nama;
        this.umur = umur;
        this.jurusan = jurusan;
    }

    public void tampilData() {
        System.out.println("Nama: " + nama);
        System.out.println("Umur: " + umur);
        System.out.println("Jurusan: " + jurusan);
    }

    public String cekKategoriUmur() {
        return (umur >= 18) ? "Dewasa" : "Remaja";
    }
}