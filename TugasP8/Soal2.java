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

class Perpangkatan {
    int basis;
    int pangkat;

    public Perpangkatan(int basis, int pangkat) {
        this.basis = basis;
        this.pangkat = pangkat;
    }

    public double hitungPangkat() {
        double hasil = 1;
        int eksponen = Math.abs(pangkat);

        for (int i = 1; i <= eksponen; i++) {
            hasil *= basis;
        }

        if (pangkat < 0) {
            return 1.0 / hasil;
        }
        return hasil;
    }
}

public class Soal2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("MENENTUKAN NILAI BERPANGKAT");
        System.out.print("Masukkan bilangan pokok : ");
        int basis = input.nextInt();

        System.out.print("Masukkan nilai pangkat : ");
        int pangkat = input.nextInt();

        Perpangkatan p = new Perpangkatan(basis, pangkat);
        System.out.println("Hasil " + basis + "^" + pangkat + " = " + p.hitungPangkat());
    }
}
