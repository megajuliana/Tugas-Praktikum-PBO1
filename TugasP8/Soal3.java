/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TugasP8;

/**
 *
 * @author ThinkPad
 */
import java.util.Scanner;

class KonversiBiner {
    int bilangan;

    public KonversiBiner(int bilangan) {
        this.bilangan = bilangan;
    }

    public String keBiner() {
        if (bilangan == 0) {
            return "0";
        }

        int temp = Math.abs(bilangan);
        String biner = "";

        while (temp > 0) {
            int sisa = temp % 2;
            biner = sisa + biner;
            temp = temp / 2;
        }

        if (bilangan < 0) {
            return "-" + biner;
        }
        return biner;
    }
}

public class Soal3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("KONVERSI BILANGAN BULAT KE BINER");
        System.out.print("Masukkan bilangan bulat (desimal) : ");
        int angka = input.nextInt();

        KonversiBiner kb = new KonversiBiner(angka);
        System.out.println("Bilangan biner dari " + angka + " = " + kb.keBiner());
    }
}