public class enkapsulasi {

    private String merk;
    private int kecepatan;

    // Konstruktor
    public enkapsulasi(String merk) {
        this.merk = merk;
        this.kecepatan = 0;
    }

    // Metode untuk mendapatkan nilai atribut merk
    public String getMerk() {
        return this.merk;
    }

    // Metode untuk mendapatkan nilai atribut kecepatan
    public int getKecepatan() {
        return this.kecepatan;
    }

    // Metode untuk mengubah nilai atribut kecepatan
    public void setKecepatan(int kecepatan) {
        if (kecepatan >= 0) {
            this.kecepatan = kecepatan;
        }
    }

    public static void main(String[] args) {
        enkapsulasi mobilA = new enkapsulasi("Toyota");
        mobilA.setKecepatan(80);
        System.out.println("Merk: " + mobilA.getMerk());
        System.out.println("Kecepatan: " + mobilA.getKecepatan() + " km/jam");
    }
}
