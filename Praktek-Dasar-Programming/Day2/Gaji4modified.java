import java.util.Scanner;
public class Gaji4modified {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)){
        int gaji_pokok, tunjangan_anak_bulanan, jumlah_anak;
        double pensiun, total_gaji;
        double presentase_pensiun =0.05;
        
        System.out.println ("masukkan gaji pokok");
        gaji_pokok = input.nextInt();
        System.out.println ("masukkan Tunjangan anak per bulan");
        tunjangan_anak_bulanan= input.nextInt();
        System.out.println ("masukkan jumlah anak");
        jumlah_anak= input.nextInt();

        pensiun=gaji_pokok*presentase_pensiun;
        total_gaji=gaji_pokok+(tunjangan_anak_bulanan*jumlah_anak)-pensiun;

        System.out.println ("Potongan simpanan dana pensiun adalah " +pensiun);
        System.out.println ("Jumlah total gaji dengan tunjangan anda adalah " +total_gaji);


    }
    
}
}
