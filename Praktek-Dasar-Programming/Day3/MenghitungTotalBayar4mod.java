import java.util.Scanner;
public class MenghitungTotalBayar4mod {
    public static void main(String[] args) {
        
        double harga4;
        double potongan4;
        double jml_bayar4;
        double diskon4 = 0.15;

        Scanner sc = new Scanner(System.in);
        harga4=sc.nextDouble();
        potongan4=harga4*diskon4;
        jml_bayar4=harga4-potongan4;
        System.out.println("Jumlah yang harus anda bayar adalah: " +jml_bayar4);    

    }
    
}
