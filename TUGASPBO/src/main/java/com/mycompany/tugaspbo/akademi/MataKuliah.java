package com.mycompany.tugaspbo.akademi;

public class MataKuliah {
    String kodeMK;
    String namaMK;

    public MataKuliah(String kodeMK, String namaMK) {
        this.kodeMK = kodeMK;
        this.namaMK = namaMK;
    }

    public void tampilkan() {
        System.out.println("Kode MK  : " + kodeMK);
        System.out.println("Nama MK  : " + namaMK);
    }
}