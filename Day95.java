public class Main {

    static int tambah(int a, int b) {
        return a + b;
    }

    static int kurang(int a, int b) {
        return a - b;
    }

    static int kali(int a, int b) {
        return a * b;
    }

    static double bagi(int a, int b) {
        return (double) a / b;
    }

    public static void main(String[] args) {

        int angka1 = 20;
        int angka2 = 5;

        System.out.println("Penjumlahan: " + tambah(angka1, angka2));
        System.out.println("Pengurangan: " + kurang(angka1, angka2));
        System.out.println("Perkalian: " + kali(angka1, angka2));
        System.out.println("Pembagian: " + bagi(angka1, angka2));
    }
}
