public class buku {
    String judul, penulis;
    int tahunTerbit;

    public buku(String judul, String penulis, int tahunTerbit) {
        this.judul = judul;
        this.penulis = penulis;
        this.tahunTerbit = tahunTerbit;
    }

    void tampilkanInfo() {
        System.out.println("=== DATA BUKU ===");
        System.out.println("Judul       : " + judul);
        System.out.println("Penulis     : " + penulis);
        System.out.println("Tahun Terbit: " + tahunTerbit);
        System.out.println();
    }

    public static void main(String[] args) {
        buku b1 = new buku("Pemrograman Java", "Andi", 2024);
        buku b2 = new buku("Dasar Pemrograman", "Budi", 2023);

        b1.tampilkanInfo();
        b2.tampilkanInfo();
    }
}