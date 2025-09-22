public class Gaji4 {
    public static void main(String[] args) {
        int gaji_pokok=3000000; 
        int tunjangan_anak=150000;
        double pensiun, total_gaji;
        double presentase_pensiun =0.05;

        pensiun= gaji_pokok*presentase_pensiun;
        total_gaji=gaji_pokok+(tunjangan_anak*3)-pensiun;

        System.out.println ("Potongan simpanan dana pensiun adalah " +pensiun);
        System.out.println ("Jumlah total gaji dengan tunjangan anda adalah " +total_gaji);


    }
    
}

