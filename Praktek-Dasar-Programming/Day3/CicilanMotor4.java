import java.util.Scanner;
public class CicilanMotor4 {
    public static void main(String[] args) {
        Scanner Arya = new Scanner(System.in);
        
        int Bulan_cicil4; 
        double Uang_muka4, Harga_motor4, Sisa_harga4, Cicilan_bulan4, Jumlah_bunga4;
        double Bunga4 = 0.01;

        System.out.println("masukkan harga motor :");
        Harga_motor4 = Arya.nextInt ();
        System.out.println("masukkan uang muka :");
        Uang_muka4 = Arya.nextInt ();
        System.out.println("berapa bulan motor dicicil :");
        Bulan_cicil4 = Arya.nextInt ();
        
        Sisa_harga4 = Harga_motor4 - Uang_muka4;
        Jumlah_bunga4 = Sisa_harga4 * Bunga4;
        Cicilan_bulan4 = (Sisa_harga4 / Bulan_cicil4) + Jumlah_bunga4;

        System.out.println("Cicilan anda per bulan adalah :" +Cicilan_bulan4);


    }
    
}
