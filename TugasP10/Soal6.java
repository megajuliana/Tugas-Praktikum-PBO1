package TugasP10;

// Superclass 
abstract class ProdukAbstract {
    protected String judul;
    protected String penulis;

    public ProdukAbstract(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }

    public void setJudul(String judul) {
        this.judul = judul;
    }

    public String getJudul() {
        return judul;
    }

    public void setPenulis(String penulis) {
        this.penulis = penulis;
    }

    public String getPenulis() {
        return penulis;
    }

    public abstract String getInfoProduk();
}

// Subclass 
class KomikAbstract extends ProdukAbstract {
    private int jumlahHalaman;

    public KomikAbstract(int jumlahHalaman, String judul, String penulis) {
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }

    @Override
    public String getInfoProduk() {
        return "Komik | Judul: " + getJudul() + " | Penulis: " + getPenulis() + " | Jumlah Halaman: " + jumlahHalaman + " halaman";
    }
}

// Subclass 
class GamesAbstract extends ProdukAbstract {
    private int waktuMain;

    public GamesAbstract(int waktuMain, String judul, String penulis) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }

    @Override
    public String getInfoProduk() {
        return "Games | Judul: " + getJudul() + " | Penulis: " + getPenulis() + " | Waktu Main: " + waktuMain + " jam";
    }
}

public class Soal6 {
    public static void main(String[] args) {
        System.out.println("ABSTRACT CLASS SUPERCLASS PRODUK");

        ProdukAbstract komik1 = new KomikAbstract(200, "Naruto", "Masashi Kishimoto");
        ProdukAbstract game1 = new GamesAbstract(50, "Uncharted", "Neil Druckmann");

        System.out.println(komik1.getInfoProduk());
        System.out.println(game1.getInfoProduk());
    }
}