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

class Faktorial {
    int angka;

    public Faktorial(int angka) {
        this.angka = angka;
    }

    public long hitungFaktorial() {
        long hasil = 1;
        for (int i = 1; i <= angka; i++) {
            hasil *= i;
        }
        return hasil;
    }
}

public class Soal1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("MENENTUKAN NILAI FAKTORIAL");
        System.out.print("Masukkan bilangan bulat positif : ");
        int n = input.nextInt();

        Faktorial f = new Faktorial(n);
        System.out.println("Hasil " + n + "! = " + f.hitungFaktorial());
    }
}
