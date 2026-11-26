/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TugasP7;

/**
 *
 * @author ThinkPad
 */
class Mobil {
    String merek;
    String warna;

    // Konstruktor inisialisasi awal objek
    Mobil(String merek, String warna) {
        this.merek = merek;
        this.warna = warna;
    }

    void infoMobil() {
        System.out.println("Merek Mobil : " + merek);
        System.out.println("Warna Mobil : " + warna);
    }
}

public class Soal1 {
    public static void main(String[] args) {
        // Mekanisme: Deklarasi (Mobil m1) + Instansiasi (new) + Inisialisasi (Mobil(...))
        Mobil m1 = new Mobil("Honda Civic", "Hitam");
        m1.infoMobil();
    }
}