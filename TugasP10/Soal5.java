package TugasP10;

// Superclass 
class ProdukEncapsulasi {
    protected String judul;
    protected String penulis;

    public ProdukEncapsulasi(String judul, String penulis) {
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

    public String getInfoProduk() {
        return "Judul: " + getJudul() + " | Penulis: " + getPenulis();
    }
}

// Subclass 
class KomikEncapsulasi extends ProdukEncapsulasi {
    private int jumlahHalaman;

    public KomikEncapsulasi(int jumlahHalaman, String judul, String penulis) {
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }

    @Override
    public String getInfoProduk() {
        return "Komik | Judul: " + getJudul() + " | Penulis: " + getPenulis() + " | Jumlah Halaman: " + jumlahHalaman + " halaman";
    }
}

// Subclass Games
class GamesEncapsulasi extends ProdukEncapsulasi {
    private int waktuMain;

    public GamesEncapsulasi(int waktuMain, String judul, String penulis) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }

    @Override
    public String getInfoProduk() {
        return "Games | Judul: " + getJudul() + " | Penulis: " + getPenulis() + " | Waktu Main: " + waktuMain + " jam";
    }
}

public class Soal5 {
    public static void main(String[] args) {
        System.out.println("SETTER DAN GETTER PADA SUPERCLASS");

        ProdukEncapsulasi komik1 = new KomikEncapsulasi(200, "Naruto", "Masashi Kishimoto");
        ProdukEncapsulasi game1 = new GamesEncapsulasi(50, "Uncharted", "Neil Druckmann");

        System.out.println("Data Awal:");
        System.out.println(komik1.getInfoProduk());
        System.out.println(game1.getInfoProduk());

        komik1.setJudul("Naruto Shippuden");
        game1.setPenulis("Naughty Dog");

        System.out.println("\nData Setelah Diubah dengan Setter:");
        System.out.println(komik1.getInfoProduk());
        System.out.println(game1.getInfoProduk());
    }
}