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

class Kasir {
    double hargaBarang;
    int jumlahBarang;
    double diskon; 
    double totalBayar;

    // 1. Constructor Overloading: Hanya harga barang saja
    public Kasir(double hargaBarang) {
        this.hargaBarang = hargaBarang;
        this.jumlahBarang = 1;
        this.diskon = 0;
        this.totalBayar = hargaBarang;
    }

    // 2. Constructor Overloading: Harga barang dan jumlah barang saja
    public Kasir(double hargaBarang, int jumlahBarang) {
        this.hargaBarang = hargaBarang;
        this.jumlahBarang = jumlahBarang;
        this.diskon = 0;
        this.totalBayar = hargaBarang * jumlahBarang;
    }

    // 3. Constructor Overloading: Data lengkap (harga, jumlah, dan diskon)
    public Kasir(double hargaBarang, int jumlahBarang, double diskon) {
        this.hargaBarang = hargaBarang;
        this.jumlahBarang = jumlahBarang;
        this.diskon = diskon;

        double subtotal = hargaBarang * jumlahBarang;
        double potongan = subtotal * (diskon / 100.0);
        this.totalBayar = subtotal - potongan;
    }

    public void tampilkanStruk(String keterangan) {
        System.out.println("\n--- " + keterangan + " ---");
        System.out.println("Harga Barang  : Rp " + hargaBarang);
        System.out.println("Jumlah Barang : " + jumlahBarang);
        System.out.println("Diskon        : " + diskon + "%");
        System.out.println("Total Bayar   : Rp " + totalBayar);
    }
}

public class Soal4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("PROGRAM KASIR (OVERLOAD CONSTRUCTOR)");
        System.out.println("Pilih mode input data:");
        System.out.println("1. Hanya Harga Barang");
        System.out.println("2. Harga Barang & Jumlah Barang");
        System.out.println("3. Data Lengkap (Harga, Jumlah, & Diskon)");
        System.out.print("Pilihan (1-3) : ");
        int pilihan = input.nextInt();

        if (pilihan == 1) {
            System.out.print("Masukkan Harga Barang : ");
            double harga = input.nextDouble();

            Kasir k1 = new Kasir(harga);
            k1.tampilkanStruk("Transaksi 1 (Harga Saja)");

        } else if (pilihan == 2) {
            System.out.print("Masukkan Harga Barang  : ");
            double harga = input.nextDouble();
            System.out.print("Masukkan Jumlah Barang : ");
            int jumlah = input.nextInt();

            Kasir k2 = new Kasir(harga, jumlah);
            k2.tampilkanStruk("Transaksi 2 (Harga & Jumlah)");

        } else if (pilihan == 3) {
            System.out.print("Masukkan Harga Barang  : ");
            double harga = input.nextDouble();
            System.out.print("Masukkan Jumlah Barang : ");
            int jumlah = input.nextInt();
            System.out.print("Masukkan Diskon (%)    : ");
            double diskon = input.nextDouble();

            Kasir k3 = new Kasir(harga, jumlah, diskon);
            k3.tampilkanStruk("Transaksi 3 (Data Lengkap)");

        } else {
            System.out.println("Pilihan tidak valid.");
        }
    }
}
