
public class KelilingLingkaran {

    static double hitungLuas(double r) {
        return Math.PI * Math.pow(r, 2);
    }

    static double hitungKeliling(double r) {
        return 2 * Math.PI * r;
    }

    public static void main(String[] args) {
        double jariJari = 7;

        double luas = hitungLuas(jariJari);
        double keliling = hitungKeliling(jariJari);

        System.out.println("Jari-jari = " + jariJari);
        System.out.println("Luas Lingkaran = " + luas);
        System.out.println("Keliling Lingkaran = " + keliling);
    }
}