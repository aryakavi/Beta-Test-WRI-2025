public class SegiEmpat4 {
    public static void main(String[] args) {
                int panjang=100;
                int lebar=50;
                int diameter_lingkaran=2;
                int sisi_persegi=2;
                double luas_tanah, luas_lingkaran, luas_persegi, luas_rumput;

                luas_tanah=panjang*lebar;
                luas_lingkaran=(0.25)*3.14*diameter_lingkaran*diameter_lingkaran;
                luas_persegi=sisi_persegi*sisi_persegi;
                luas_rumput=luas_tanah-luas_lingkaran-luas_persegi; 

                System.out.println("Luas tanah ber-rumput adalah:" +luas_rumput);
            }
        }



