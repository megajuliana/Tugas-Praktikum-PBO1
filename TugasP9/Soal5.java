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
class Produk {
    String judul;
    String penulis;

    public Produk(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }
}

// Subclass 
class Komik extends Produk {
    public Komik(String judul, String penulis) {
        super(judul, penulis);
    }

    public void getInfoProduk() {
        System.out.println("Komik   | Judul: " + judul + " | Penulis: " + penulis);
    }
}

// Subclass 
class Games extends Produk {
    public Games(String judul, String penulis) {
        super(judul, penulis);
    }

    public void getInfoProduk() {
        System.out.println("Games   | Judul: " + judul + " | Penulis: " + penulis);
    }
}

public class Soal5 {
    public static void main(String[] args) {
        System.out.println("PEWARISAN PRODUK");

        Komik komik1 = new Komik("Naruto", "Masashi Kishimoto");
        Games game1 = new Games("Uncharted", "Neil Druckmann");

        komik1.getInfoProduk();
        game1.getInfoProduk();
    }
}
