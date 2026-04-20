
class Binatang {
    // Properti dan method umum
}

class Mamalia extends Binatang {
    // Properti dan method tambahan untuk mamalia
}

class Anjing extends Mamalia {
    // Properti dan method tambahan untuk anjing
}

// Superclass
class Kendaraan {
    // Atribut
    protected String merk;
    protected int kecepatan;

    // Konstruktor
    public Kendaraan(String merk) {
        this.merk = merk;
        this.kecepatan = 0;
    }

    // Metode
    public void setKecepatan(int kecepatan) {
        this.kecepatan = kecepatan;
    }

    public int getKecepatan() {
        return this.kecepatan;
    }

    public String getMerk() {
        return this.merk;
    }
}

// Subclass
class Mobil extends Kendaraan {
    // Atribut tambahan
    private int jumlahPintu;

    // Konstruktor
    public Mobil(String merk, int jumlahPintu) {
        super(merk); // Memanggil konstruktor superclass
        this.jumlahPintu = jumlahPintu;
    }

    // Metode tambahan
    public int getJumlahPintu() {
        return this.jumlahPintu;
    }
}

public class inheritance {
    public static void main(String[] args) {

        // Membuat objek dari subclass
        Mobil mobilA = new Mobil("Toyota", 4);

        // Mengakses metode dari superclass
        mobilA.setKecepatan(80);
        System.out.println("Merk: " + mobilA.getMerk());
        System.out.println("Kecepatan: " + mobilA.getKecepatan() + " km/jam");
        System.out.println("Jumlah Pintu: " + mobilA.getJumlahPintu());
    }
}
