import java.util.Scanner;

public class trxpenjualan {
    private String kodeBarang, namaBarang;
    private int harga, stok;

    public trxpenjualan(String kode, String nama, int harga, int stok) {
        this.kodeBarang = kode;
        this.namaBarang = nama;

        if (harga > 0 && stok >= 0) {
            this.harga = harga;
            this.stok = stok;
        } else {
            this.harga = 1;
            this.stok = 0;
            System.out.println("Harga atau stok tidak valid!");
        }
    }
}