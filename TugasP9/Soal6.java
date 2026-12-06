/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TugasP9;

/**
 *
 * @author ThinkPad
 */
// Superclass
class ProdukDetail {
    String judul;
    String penulis;

    public ProdukDetail(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }

    public void getInfoProduk() {
        System.out.println("Judul: " + judul + " | Penulis: " + penulis);
    }
}

// Subclass 
class KomikDetail extends ProdukDetail {
    int jumlahHalaman;

    public KomikDetail(int jumlahHalaman, String judul, String penulis) {
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }

    @Override
    public void getInfoProduk() {
        System.out.println("Komik | Judul: " + judul + " | Penulis: " + penulis + " | Jumlah Halaman: " + jumlahHalaman + " halaman");
    }
}

// Subclass 
class GamesDetail extends ProdukDetail {
    int waktuMain;

    public GamesDetail(int waktuMain, String judul, String penulis) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }

    @Override
    public void getInfoProduk() {
        System.out.println("Games | Judul: " + judul + " | Penulis: " + penulis + " | Waktu Main: " + waktuMain + " jam");
    }
}

public class Soal6 {
    public static void main(String[] args) {
        System.out.println("PEWARISAN PRODUK LENGKAP");

        KomikDetail komik1 = new KomikDetail(200, "Naruto", "Masashi Kishimoto");
        GamesDetail game1 = new GamesDetail(50, "Uncharted", "Neil Druckmann");

        komik1.getInfoProduk();
        game1.getInfoProduk();
    }
}
