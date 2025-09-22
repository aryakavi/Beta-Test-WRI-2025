
public class ContohOperator04 {
    public static void main(String[] args) {

        int x4 = 10;
        System.out.println("x++=" + x4++);
        System.out.println("Setelah evaluasi, x =" + x4);
        x4 = 10;
        System.out.println("++x = " + ++x4);
        System.out.println("Setelah evaluasi, x = " + x4);
        int y4 = 12;
        System.out.println(x4 > y4 || y4 == x4 && y4 <= x4);
        int z4 = x4 ^ y4;
        System.out.println("Hasil x ^ y adalah " + z4);
        z4 %= 2;
        System.out.println("Hasil akhir " + z4);
    }
}
