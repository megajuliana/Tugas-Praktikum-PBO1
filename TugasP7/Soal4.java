/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TugasP7;

/**
 *
 * @author ThinkPad
 */
class SumpahPemuda {
    String pembuka;

    SumpahPemuda() {
        pembuka = "Kami putra dan putri Indonesia";
    }

    void tampilkanSumpah() {
        System.out.println(pembuka + ", mengaku bertumpah darah yang satu, tanah air Indonesia.");
        System.out.println(pembuka + ", mengaku berbangsa yang satu, bangsa Indonesia.");
        System.out.println(pembuka + ", menjunjung bahasa persatuan, bahasa Indonesia.");
    }
}

public class Soal4 {
    public static void main(String[] args) {
        SumpahPemuda sp = new SumpahPemuda();
        sp.tampilkanSumpah();
    }
}