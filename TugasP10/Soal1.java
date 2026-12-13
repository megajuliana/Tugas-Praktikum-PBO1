package TugasP10;

// Superclass 
class Bentuk {
    public double luas() {
        System.out.println("Menghitung luas bentuk...");
        return 0;
    }
}

// Subclass 
class PersegiPanjang extends Bentuk {
    double panjang;
    double lebar;

    public PersegiPanjang(double panjang, double lebar) {
        this.panjang = panjang;
        this.lebar = lebar;
    }

    @Override
    public double luas() {
        return panjang * lebar;
    }
}

// Subclass 
class BujurSangkar extends Bentuk {
    double sisi;

    public BujurSangkar(double sisi) {
        this.sisi = sisi;
    }

    @Override
    public double luas() {
        return sisi * sisi;
    }
}

// Subclass 
class Segitiga extends Bentuk {
    double alas;
    double tinggi;

    public Segitiga(double alas, double tinggi) {
        this.alas = alas;
        this.tinggi = tinggi;
    }

    @Override
    public double luas() {
        return 0.5 * alas * tinggi;
    }
}

// Subclass 
class Lingkaran extends Bentuk {
    double jariJari;

    public Lingkaran(double jariJari) {
        this.jariJari = jariJari;
    }

    @Override
    public double luas() {
        return Math.PI * jariJari * jariJari;
    }
}

public class Soal1 {
    public static void main(String[] args) {
        System.out.println("POLIMORFISME BENTUK");

        Bentuk b1 = new PersegiPanjang(10, 5);
        Bentuk b2 = new BujurSangkar(6);
        Bentuk b3 = new Segitiga(8, 4);
        Bentuk b4 = new Lingkaran(7);

        System.out.println("Luas Persegi Panjang (10 x 5) : " + b1.luas());
        System.out.println("Luas Bujur Sangkar (sisi 6)   : " + b2.luas());
        System.out.println("Luas Segitiga (alas 8, t 4)   : " + b3.luas());
        System.out.println("Luas Lingkaran (r = 7)        : "+ b4.luas());
                
    }
}