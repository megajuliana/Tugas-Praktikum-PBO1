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
class Hewan {
    String kategori;

    public Hewan(String kategori) {
        this.kategori = kategori;
    }

    public void tampilKategori() {
        System.out.println("- " + kategori);
    }
}

// Subclass 1
class HewanKakiDua extends Hewan {
    String contoh = "kangguru, ayam, bebek, dll";

    public HewanKakiDua() {
        super("hewan berkaki dua");
    }

    public void tampilContoh() {
        System.out.println("- " + kategori + ": " + contoh);
    }
}

// Subclass 2
class HewanKakiEnam extends Hewan {
    String contoh = "capung, nyamuk, kupu-kupu, dll";

    public HewanKakiEnam() {
        super("hewan berkaki enam");
    }

    public void tampilContoh() {
        System.out.println("- " + kategori + ": " + contoh);
    }
}

// Subclass 3
class HewanKakiEmpat extends Hewan {
    String contoh = "kucing, anjing, kuda, dll";

    public HewanKakiEmpat() {
        super("hewan berkaki empat");
    }

    public void tampilContoh() {
        System.out.println("- " + kategori + ": " + contoh);
    }
}

// Subclass 4
class HewanKakiDelapan extends Hewan {
    String contoh = "kepiting, belalang, laba-laba, dll";

    public HewanKakiDelapan() {
        super("hewan berkaki delapan");
    }

    public void tampilContoh() {
        System.out.println("- " + kategori + ": " + contoh);
    }
}

public class Soal1 {
    public static void main(String[] args) {
        HewanKakiDua h2 = new HewanKakiDua();
        HewanKakiEnam h6 = new HewanKakiEnam();
        HewanKakiEmpat h4 = new HewanKakiEmpat();
        HewanKakiDelapan h8 = new HewanKakiDelapan();

        System.out.println("Macam-macam hewan:");
        h2.tampilKategori();
        h6.tampilKategori();
        h4.tampilKategori();
        h8.tampilKategori();

        System.out.println("Contoh hewan:");
        h2.tampilContoh();
        h6.tampilContoh();
        h4.tampilContoh();
        h8.tampilContoh();
    }
}
