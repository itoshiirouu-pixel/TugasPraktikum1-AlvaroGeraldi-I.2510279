class BinatangSuara {
    void suara() {
        System.out.println("Suara binatang");
    }
}

class AnjingSuara extends BinatangSuara {
    @Override
    void suara() {
        System.out.println("Guk guk");
    }
}

class Matematika {
    int tambah(int a, int b) {
        return a + b;
    }

    double tambah(double a, double b) {
        return a + b;
    }
}

public class polymorphism {
    public static void main(String[] args) {

        // Contoh Overriding
        BinatangSuara binatang = new BinatangSuara();
        binatang.suara();

        AnjingSuara anjing = new AnjingSuara();
        anjing.suara();

        // Contoh Overloading
        Matematika mat = new Matematika();
        System.out.println("Hasil int    : " + mat.tambah(5, 3));
        System.out.println("Hasil double : " + mat.tambah(5.5, 3.2));
    }
}
