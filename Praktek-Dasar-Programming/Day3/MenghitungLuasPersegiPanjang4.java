import java.util.Scanner;
public class MenghitungLuasPersegiPanjang4 {
    public static void main(String[] args) {
        int panjang4;
        int lebar4;
        int luas4;
       
        Scanner Arya = new Scanner(System.in);
        System.out.print("Masukkan panjang: ");
        panjang4 = Arya.nextInt();
        System.out.print("Masukkan lebar: ");
        lebar4 = Arya.nextInt();

        luas4 = panjang4*lebar4;

        System.out.println("Luas persegi panjang :" +luas4);

    }
}
