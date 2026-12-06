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
class BangunRuang {
    private double sisi;

    public void setSisi(double sisi) {
        this.sisi = sisi;
    }

    public double getSisi() {
        return sisi;
    }
}

// Subclass 
class Kubus extends BangunRuang {

    public double hitungVolume() {
        double s = getSisi();
        return s * s * s;
    }

    public void tampilHasil() {
        System.out.println("\nHASIL PERHITUNGAN VOLUME KUBUS");
        System.out.println("Panjang Sisi : " + getSisi());
        System.out.println("Volume Kubus : " + hitungVolume());
    }
}

public class Soal3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("TUGAS 3: VOLUME KUBUS");
        System.out.print("Masukkan panjang sisi kubus : ");
        double sisi = input.nextDouble();

        Kubus k = new Kubus();
        k.setSisi(sisi);
        k.tampilHasil();

        input.close();
    }
}
