/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TugasP8;

/**
 *
 * @author ThinkPad
 */
class PersegiPanjang {
    double panjang;
    double lebar;

    public PersegiPanjang(double panjang, double lebar) {
        this.panjang = panjang;
        this.lebar = lebar;
    }

    public double hitungLuas() {
        return panjang * lebar;
    }
}

class PenghitungBidang {
    public double hitungLuasHitam(PersegiPanjang luar, PersegiPanjang dalam) {
        return luar.hitungLuas() - dalam.hitungLuas();
    }
}

public class Soal5 {
    public static void main(String[] args) {
        System.out.println("LUAS BIDANG HITAM (OBJEK SEBAGAI PARAMETER");

        PersegiPanjang bidangLuar = new PersegiPanjang(10, 5);
        PersegiPanjang bidangDalam = new PersegiPanjang(8, 4);

        PenghitungBidang kalkulator = new PenghitungBidang();
        double luasHitam = kalkulator.hitungLuasHitam(bidangLuar, bidangDalam);

        System.out.println("Luas Bidang Luar (10 x 5)  : " + bidangLuar.hitungLuas());
        System.out.println("Luas Bidang Dalam (8 x 4)  : " + bidangDalam.hitungLuas());
        System.out.println("Luas Bidang Berwarna Hitam : " + luasHitam);
    }
}