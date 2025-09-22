import java.util.Scanner;
public class GajiKaryawan4 {
    public static void main(String[] args) {
        int gajiPokok4;
        double bonus4, totGaji4;
        double tunjTransp4 = 600000;
        double tunjMkn4 = 400000;

        Scanner Arya = new Scanner(System.in);
        gajiPokok4 = Arya.nextInt();
        bonus4 = 0.05*gajiPokok4;
        totGaji4 = gajiPokok4 + tunjTransp4 + tunjMkn4 + bonus4 - (0.1*gajiPokok4);

System.out.println("Bonus bulanan anda adalah Rp." +bonus4);
System.out.println("Gaji yang diterima adalah Rp." +totGaji4);    }
    
}
