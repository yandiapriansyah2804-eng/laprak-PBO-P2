package pertemuan2;

public class KonversiSuhu {
    public static void main(String[] args) {
        double C = 10;
        double F = 15;
        double R = 5;

        
        double cKeF = (9.0 / 5.0) * C + 32;
        double fKeC = (5.0 / 9.0) * (F - 32);
        System.out.println("=== a. Celcius <-> Fahrenheit ===");
        System.out.println(C + " C = " + cKeF + " F");
        System.out.println(F + " F = " + fKeC + " C");

        
        double cKeR = (4.0 / 5.0) * C;
        double rKeC = (5.0 / 4.0) * R;
        System.out.println("\n=== b. Celcius <-> Reamur ===");
        System.out.println(C + " C = " + cKeR + " R");
        System.out.println(R + " R = " + rKeC + " C");

        
        double fKeR = (4.0 / 9.0) * (F - 32);
        double rKeF = (9.0 / 4.0) * R + 32;
        System.out.println("\n=== c. Fahrenheit <-> Reamur ===");
        System.out.println(F + " F = " + fKeR + " R");
        System.out.println(R + " R = " + rKeF + " F");
    }
}