/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TugasP8;

import java.util.Scanner;

/**
 *
 * @author ThinkPad
 */
class HasilRataRata {
    double[] daftarNilai;
    double total;
    double rataRata;

    public HasilRataRata(double[] daftarNilai, double total, double rataRata) {
        this.daftarNilai = daftarNilai;
        this.total = total;
        this.rataRata = rataRata;
    }

    public void tampilkanHasil() {
        System.out.println("\nHASIL PERHITUNGAN RATA-RATA");
        System.out.print("Daftar Nilai   : ");
        for (double n : daftarNilai) {
            System.out.print(n + "  ");
        }
        System.out.println("\nTotal Nilai    : " + total);
        System.out.println("Nilai Rata-rata: " + rataRata);
    }
}

class KalkulatorRataRata {
    double[] nilai;

    public KalkulatorRataRata(double... nilai) {
        this.nilai = nilai;
    }

    public HasilRataRata hitungRataRata() {
        double total = 0;
        for (double angka : nilai) {
            total += angka;
        }
        double rata = (nilai.length > 0) ? (total / nilai.length) : 0;

        return new HasilRataRata(nilai, total, rata);
    }
}

public class Soal6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("RATA-RATA (CONSTRUCTOR & RETURN OBJEK)");
        System.out.print("Masukkan jumlah data nilai : ");
        int jumlah = input.nextInt();

        double[] dataInput = new double[jumlah];
        for (int i = 0; i < jumlah; i++) {
            System.out.print("Masukkan nilai ke-" + (i + 1) + " : ");
            dataInput[i] = input.nextDouble();
        }

        KalkulatorRataRata kalkulator = new KalkulatorRataRata(dataInput);

        HasilRataRata hasilObjek = kalkulator.hitungRataRata();
        hasilObjek.tampilkanHasil();
    }
}
