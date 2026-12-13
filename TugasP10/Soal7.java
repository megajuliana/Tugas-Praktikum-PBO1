package TugasP10;

// Superclass 
class Kendaraan {
    public String model;

    public Kendaraan(String model) {
        this.model = model;
    }

    public void informasi() {
        System.out.println("Model Kendaraan : " + model);
    }
}

// Subclass 
class Mobil extends Kendaraan {
    public String nama;
    public String jenis;

    public Mobil(String model, String nama, String jenis) {
        super(model);
        this.nama = nama;
        this.jenis = jenis;
    }

    @Override
    public void informasi() {
        System.out.println("DATA MOBIL");
        System.out.println("Model : " + model);
        System.out.println("Nama  : " + nama);
        System.out.println("Jenis : " + jenis);
    }
}

// Subclass
class Pesawat extends Kendaraan {
    public String nama;
    public String jenis;

    public Pesawat(String model, String nama, String jenis) {
        super(model);
        this.nama = nama;
        this.jenis = jenis;
    }

    @Override
    public void informasi() {
        System.out.println("DATA PESAWAT");
        System.out.println("Model : " + model);
        System.out.println("Nama  : " + nama);
        System.out.println("Jenis : " + jenis);
    }
}

// Subclass 
class KapalLaut extends Kendaraan {
    public String nama;
    public String jenis;

    public KapalLaut(String model, String nama, String jenis) {
        super(model);
        this.nama = nama;
        this.jenis = jenis;
    }

    @Override
    public void informasi() {
        System.out.println("DATA KAPAL LAUT");
        System.out.println("Model : " + model);
        System.out.println("Nama  : " + nama);
        System.out.println("Jenis : " + jenis);
    }
}

public class Soal7 {
    public static void main(String[] args) {
        System.out.println("DIAGRAM KELAS KENDARAAN");
        
        Kendaraan k1 = new Mobil("Transportasi Darat", "Toyota Avanza", "MPV");
        Kendaraan k2 = new Pesawat("Transportasi Udara", "Boeing 737", "Pesawat Komersial");
        Kendaraan k3 = new KapalLaut("Transportasi Laut", "KM Kelud", "Kapal Penumpang");

        k1.informasi();
        System.out.println();
        k2.informasi();
        System.out.println();
        k3.informasi();
    }
}