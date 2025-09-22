import java.util.Scanner;
public class TotalBiayaBensin4 {
    public static void main(String[] args) {
        Scanner Arya = new Scanner (System.in);

        double Bensin_KM4, Jarak4, Biaya4;
        double Harga_bensin4 = 10000;

        Bensin_KM4 = (Harga_bensin4/2);

        System.out.println("Masukkan jarak tempuh mobil :");
        Jarak4 = Arya.nextDouble();
        Biaya4 = Jarak4 * Bensin_KM4;

        System.out.println("Total biaya bensin yang dibutuhkan :" +Biaya4);

    }
}
