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

class HitungRekursif {
    int faktorial(int n) {
        if (n <= 1) {
            return 1; 
        } else {
            return n * faktorial(n - 1); 
        }
    }
}

public class Soal5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        HitungRekursif hr = new HitungRekursif();

        System.out.print("Masukkan bilangan untuk dihitung faktorialnya : ");
        int angka = input.nextInt();

        System.out.println("Hasil " + angka + "! = " + hr.faktorial(angka));
    }
}
