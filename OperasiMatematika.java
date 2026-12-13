package pertemuan2;

public class OperasiMatematika {
    public static void main(String[] args) {
        int x = 22;
        int y = 33;

        int penjumlahan = x + y;
        int pengurangan = x - y;
        int perkalian = x * y;
        double pembagian = (double) x / y;

        System.out.println("Penjumlahan (x + y) : " + penjumlahan);
        System.out.println("Pengurangan (x - y) : " + pengurangan);
        System.out.println("Perkalian   (x * y) : " + perkalian);
        System.out.println("Pembagian   (x / y) : " + pembagian);
    }
}