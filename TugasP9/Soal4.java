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
class HewanPeliharaan {
    String nama;

    public void makan() {
        System.out.println(nama + " sedang makan.");
    }
}

// Subclass 
class Kucing extends HewanPeliharaan {
    public String display() {
        return nama;
    }
}

public class Soal4 {
    public static void main(String[] args) {
        System.out.println("PEWARISAN HEWAN & KUCING");

        Kucing k = new Kucing();
        k.nama = "Milo";

        System.out.println("Nama Hewan : " + k.display());

        k.makan();
    }
}
