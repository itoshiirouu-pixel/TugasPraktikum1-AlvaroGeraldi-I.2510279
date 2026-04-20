abstract class Bentuk {
    abstract void gambar();
}

class Lingkaran extends Bentuk {
    void gambar() {
        System.out.println("Menggambar lingkaran");
    }
}

public abstract class abstraksi {
    // Atribut
    protected String merk;

    // Konstruktor
    public abstraksi(String merk) {
        this.merk = merk;
    }

    // Metode abstrak
    public abstract void bergerak();

    // Metode konkret
    public String getMerk() {
        return this.merk;
    }
}

// Kelas turunan dari kelas abstrak
class MobilAbstrak extends abstraksi {
    // Konstruktor
    public MobilAbstrak(String merk) {
        super(merk);
    }

    // Implementasi metode abstrak
    // @Override
    public void bergerak() {
        System.out.println("Mobil bergerak dengan roda.");
    }
}

class Kapal extends abstraksi {
    // Konstruktor
    public Kapal(String merk) {
        super(merk);
    }

    // Implementasi metode abstrak
    // @Override
    public void bergerak() {
        System.out.println("Kapal bergerak di atas air.");
    }
}

class Main {
    public static void main(String[] args) {
        // Membuat objek dari kelas turunan
        abstraksi mobilA = new MobilAbstrak("Toyota");
        abstraksi kapalA = new Kapal("Titanic");

        // Memanggil metode
        mobilA.bergerak(); // Output: Mobil bergerak dengan roda.
        kapalA.bergerak(); // Output: Kapal bergerak di atas air.

        // Contoh abstraksi Bentuk
        Bentuk b = new Lingkaran();
        b.gambar();
    }
}
