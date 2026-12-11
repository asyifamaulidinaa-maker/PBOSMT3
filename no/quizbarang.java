
public class quizbarang {
    private String kodeBarang, namaBarang;
    private int harga, stok;

    public quizbarang(String kode, String nama, int harga, int stok) {
        this.kodeBarang = kode;
        this.namaBarang = nama;

        if (harga > 0 && stok >= 0) {
            this.harga = harga;
            this.stok = stok;
        } else {
            
        }
    }
}