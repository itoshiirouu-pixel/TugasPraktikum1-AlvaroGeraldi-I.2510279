public class switch_case {
    public static void main(String[] args) {

        char nilai = 'A';

        switch (nilai) {
            case 'A':
                System.out.println("Nilai sangat baik");
                break;
            case 'B':
                System.out.println("Nilai baik");
                break;
            case 'C':
                System.out.println("Nilai cukup");
                break;
            default:
                System.out.println("Nilai tidak valid");
                break;
        }
    }
}
