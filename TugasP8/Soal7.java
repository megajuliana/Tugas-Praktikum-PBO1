/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TugasP8;

/**
 *
 * @author ThinkPad
 */
class DeretAngka {
    int[] barisan;

    public DeretAngka(int panjang) {
        this.barisan = new int[panjang];
    }

    public void tampilkan() {
        System.out.print("Barisan angka : {");
        for (int i = 0; i < barisan.length; i++) {
            System.out.print(barisan[i]);
            if (i < barisan.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("}");
    }
}

class PengolahDeret {
    // Konsep pass-by-reference: menerima referensi objek DeretAngka
    public void isiBarisanGeometri(DeretAngka refObjek, int nilaiAwal, int pengali) {
        int nilaiSekarang = nilaiAwal;
        for (int i = 0; i < refObjek.barisan.length; i++) {
            refObjek.barisan[i] = nilaiSekarang;
            nilaiSekarang *= pengali; // Pola dikali 2: 6 -> 12 -> 24 -> 48 -> 96
        }
    }
}

public class Soal7 {
    public static void main(String[] args) {
        System.out.println("BARISAN ANGKA (PASS-BY-REFERENCE)");

        DeretAngka data = new DeretAngka(5);

        PengolahDeret pengolah = new PengolahDeret();
        pengolah.isiBarisanGeometri(data, 6, 2);

        data.tampilkan();
    }
}
