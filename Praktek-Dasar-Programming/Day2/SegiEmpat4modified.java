import java.util.Scanner;

public class SegiEmpat4modified {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
                int panjang, lebar, diameter_lingkaran, sisi_persegi;
                double luas_tanah, luas_lingkaran, luas_persegi, luas_rumput;

                System.out.print("Masukkan lebar:");
                lebar = sc.nextInt();
                System.out.print("Masukkan panjang:");
                panjang = sc.nextInt();
                System.out.print("Masukkan diameter lingkaran kolam 1:");
                diameter_lingkaran = sc.nextInt();
                System.out.print("Masukkan sisi persegi kolam 2:");
                sisi_persegi = sc.nextInt();

                luas_tanah=panjang*lebar;
                luas_lingkaran=(0.25)*3.14*diameter_lingkaran*diameter_lingkaran;
                luas_persegi=sisi_persegi*sisi_persegi;
                luas_rumput=luas_tanah-luas_lingkaran-luas_persegi; 
                
                System.out.println("Luas tanah ber-rumput adalah:" +luas_rumput);

        }
    }



