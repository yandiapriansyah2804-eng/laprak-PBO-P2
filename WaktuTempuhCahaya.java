package pertemuan2;

public class WaktuTempuhCahaya {
    public static void main(String[] args) {
        double kecepatanCahaya = 300000.0; 
        double jarakBulan = 384400.0;      
        double jarakMatahari = 152100000.0; 

        double waktuBulanDetik = jarakBulan / kecepatanCahaya;
        double waktuMatahariDetik = jarakMatahari / kecepatanCahaya;
        double waktuMatahariMenit = waktuMatahariDetik / 60.0;

        System.out.printf("Waktu ke Bulan    : %.2f detik%n", waktuBulanDetik);
        System.out.printf("Waktu ke Matahari : %.2f detik (%.2f menit)%n",
                waktuMatahariDetik, waktuMatahariMenit);
    }
}
