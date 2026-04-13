package com.mycompany.tugaspbo;

import com.mycompany.tugaspbo.akademi.MataKuliah;

public class App {
    public static void main(String[] args) {

        // Memanggil Mahasiswa
        System.out.println("=== Data Mahasiswa ===");
        Mahasiswa mhs = new Mahasiswa("2410010414", "Ahmad Zainal Febryan", 3.92, 4);
        mhs.tampilkan();

        System.out.println();

        // Memanggil Mata Kuliah
        System.out.println("=== Data Mata Kuliah ===");
        MataKuliah mk = new MataKuliah("MK001", "Pemrograman Berorientasi Objek");
        mk.tampilkan();
    }
}