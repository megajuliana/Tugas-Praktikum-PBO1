package TugasP10;

// Superclass 
class Produk {
    String judul;
    String penulis;

    public Produk(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }

    // Method mengembalikan nilai String berisi property superclass
    public String getInfoProduk() {
        return "Judul: " + judul + " | Penulis: " + penulis;
    }
}

// Subclass 
class Komik extends Produk {
    int jumlahHalaman;

    public Komik(int jumlahHalaman, String judul, String penulis) {
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }

    // Override method getInfoProduk() dengan mengembalikan gabungan property superclass & subclass
    @Override
    public String getInfoProduk() {
        return "Komik | " + super.getInfoProduk() + " | Jumlah Halaman: " + jumlahHalaman + " halaman";
    }
}

// Subclass 
class Games extends Produk {
    int waktuMain;

    public Games(int waktuMain, String judul, String penulis) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }

    // Override method getInfoProduk() dengan mengembalikan gabungan property superclass & subclass
    @Override
    public String getInfoProduk() {
        return "Games | " + super.getInfoProduk() + " | Waktu Main: " + waktuMain + " jam";
    }
}

public class Soal3 {
    public static void main(String[] args) {
        System.out.println("OVERRIDE METHOD RETURN PROPERTY");

        Produk komik1 = new Komik(200, "Naruto", "Masashi Kishimoto");
        Produk game1 = new Games(50, "Uncharted", "Neil Druckmann");

        // Mencetak nilai String yang dikembalikan oleh method getInfoProduk()
        System.out.println(komik1.getInfoProduk());
        System.out.println(game1.getInfoProduk());
    }
}