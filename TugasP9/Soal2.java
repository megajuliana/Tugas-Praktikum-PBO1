/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TugasP9;

/**
 *
 * @author ThinkPad
 */
import java.util.Scanner;

// Superclass 
class BangunDatar {
    protected double alas;
    protected double tinggi;

    protected void setUkuran(double alas, double tinggi) {
        this.alas = alas;
        this.tinggi = tinggi;
    }
}

// Subclass 
class Segitiga extends BangunDatar {

    public double hitungLuas() {
        // Mengakses langsung atribut protected 'alas' dan 'tinggi' milik superclass
        return 0.5 * alas * tinggi;
    }

    public void tampilHasil() {
        System.out.println("\nHASIL PERHITUNGAN LUAS SEGITIGA");
        System.out.println("Alas           : " + alas);
        System.out.println("Tinggi         : " + tinggi);
        System.out.println("Luas Segitiga  : " + hitungLuas());
    }
}

public class Soal2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("LUAS SEGITIGA");
        System.out.print("Masukkan panjang alas   : ");
        double alas = input.nextDouble();

        System.out.print("Masukkan tinggi segitiga: ");
        double tinggi = input.nextDouble();

        Segitiga s = new Segitiga();
        s.setUkuran(alas, tinggi);
        s.tampilHasil();

        input.close();
    }
}
