public class Main {

    static int faktorial(int angka) {
        if (angka == 1) {
            return 1;
        }

        return angka * faktorial(angka - 1);
    }

    public static void main(String[] args) {
        System.out.println("Hasil: " + faktorial(5));
    }
}
