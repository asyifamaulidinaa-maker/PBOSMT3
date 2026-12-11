package Pertemuan7;

public class CallFrameVariables {
    public static void main(String[] args) {
        int harga = 150000;
        int bulan = 3;

        System.out.println("Harga bimbel per bulan: Rp " + harga);
        System.out.println("Jumlah bulan: " + bulan);

        int total = hitungBiaya(harga, bulan);

        System.out.println("Total biaya bimbel: Rp " + total);
    }

    static int hitungBiaya(int harga, int bulan) {
        int total = harga * bulan;

        System.out.println("\nMethod hitungBiaya dijalankan");
        System.out.println("Harga: Rp " + harga);
        System.out.println("Jumlah bulan: " + bulan);

        return total;
    }
}
