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

class PersegiPanjang {
    double panjang;
    double lebar;

    double hitungKeliling() {
        return 2 * (panjang + lebar);
    }
}

public class Soal2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        PersegiPanjang pp = new PersegiPanjang();

        System.out.print("Masukkan panjang : ");
        pp.panjang = input.nextDouble();
        System.out.print("Masukkan lebar   : ");
        pp.lebar = input.nextDouble();

        System.out.println("Keliling Persegi Panjang = " + pp.hitungKeliling());
    }
}