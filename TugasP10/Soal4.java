package TugasP10;

// Superclass 
class ProdukProtected {
    protected String judul;
    protected String penulis;

    public ProdukProtected(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }

    public String getInfoProduk() {
        return "Judul: " + judul + " | Penulis: " + penulis;
    }
}

// Subclass 
class KomikProtected extends ProdukProtected {
    private int jumlahHalaman;

    public KomikProtected(int jumlahHalaman, String judul, String penulis) {
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }

    @Override
    public String getInfoProduk() {
        return "Komik | Judul: " + judul + " | Penulis: " + penulis + " | Jumlah Halaman: " + jumlahHalaman + " halaman";
    }
}

// Subclass 
class GamesProtected extends ProdukProtected {
    private int waktuMain;

    public GamesProtected(int waktuMain, String judul, String penulis) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }

    @Override
    public String getInfoProduk() {
        return "Games | Judul: " + judul + " | Penulis: " + penulis + " | Waktu Main: " + waktuMain + " jam";
    }
}

public class Soal4 {
    public static void main(String[] args) {
        System.out.println("HAK AKSES PROTECTED PADA SUPERCLASS");

        ProdukProtected komik1 = new KomikProtected(200, "Naruto", "Masashi Kishimoto");
        ProdukProtected game1 = new GamesProtected(50, "Uncharted", "Neil Druckmann");

        System.out.println(komik1.getInfoProduk());
        System.out.println(game1.getInfoProduk());
    }
}