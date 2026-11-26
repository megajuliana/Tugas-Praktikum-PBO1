/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TugasP7;

/**
 *
 * @author ThinkPad
 */
import java.util.Scanner;

class TebakLahir {
    int hitungTebakan(int bulan, int tanggal) {
        int langkah1 = (bulan * 2) + 5;
        int langkah2 = (langkah1 * 50) + tanggal;
        int hasilAkhir = langkah2 - 250;
        return hasilAkhir;
    }
}

public class Soal3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        TebakLahir tl = new TebakLahir();

        System.out.print("Masukkan bulan lahir (1-12)   : ");
        int bulan = input.nextInt();
        System.out.print("Masukkan tanggal lahir (1-31) : ");
        int tanggal = input.nextInt();

        int hasil = tl.hitungTebakan(bulan, tanggal);
        System.out.println("Hasil akhir (Bulan & Tanggal) = " + hasil);
    }
}
