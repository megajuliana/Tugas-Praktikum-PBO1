/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TugasP7;

/**
 *
 * @author ThinkPad
 */
class Dosen {
    String nama;
    String status = "Dosen Fakultas Teknik";

    Dosen(String nama) {
        this.nama = nama;
    }
}

class MahasiswaFT {
    String nama;
    String status = "Mahasiswa Fakultas Teknik";

    MahasiswaFT(String nama) {
        this.nama = nama;
    }
}

class Staff {
    String nama;
    String status = "Staff Fakultas Teknik";

    Staff(String nama) {
        this.nama = nama;
    }
}

class Civitas {
    Dosen dosen;
    MahasiswaFT mahasiswa;
    Staff staff;

    Civitas(Dosen dosen, MahasiswaFT mahasiswa, Staff staff) {
        this.dosen = dosen;
        this.mahasiswa = mahasiswa;
        this.staff = staff;
    }

    void tampilkanCivitas() {
        System.out.println("CIVITAS AKADEMIKA FAKULTAS TEKNIK");
        System.out.println("1. Nama   : " + dosen.nama + " , Status : " + dosen.status);
        System.out.println("2. Nama   : " + mahasiswa.nama + " , Status : " + mahasiswa.status);
        System.out.println("3. Nama   : " + staff.nama + " , Status : " + staff.status);
    }
}

public class Soal6 {
    public static void main(String[] args) {
        Dosen d = new Dosen("Pak Lalan");
        MahasiswaFT m = new MahasiswaFT("Mega Juliana");
        Staff s = new Staff("Bu Rina");

        Civitas civitasFT = new Civitas(d, m, s);
        civitasFT.tampilkanCivitas();
    }
}
