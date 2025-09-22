import java.util.Scanner;
public class MenghitungTotalBayar4 {
    public static void main(String[] args) {
        
        int harga4;
        double potongan4;
        double jml_bayar4;
        double diskon4 = 0.15;

        Scanner sc = new Scanner(System.in);
        harga4=sc.nextInt();
        potongan4=harga4*diskon4;
        jml_bayar4=harga4-potongan4;
        System.out.println("Jumlah yang harus anda bayar adalah: " +jml_bayar4);    

    }
    
}
