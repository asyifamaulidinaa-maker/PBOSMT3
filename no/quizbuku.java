public class quizbuku {
    String judul, penulis;
    int tahunTerbit;

    public quizbuku(String judul, String penulis, int tahunTerbit){
        this.judul = judul;
        this.penulis = penulis;
        this.tahunTerbit = tahunTerbit;
    }

    void tampilkanInfo(){
        System.out.println("\n===DATA BUKU===");
        System.out.println("Judul       : " + judul);
        System.out.println("Penulis     : " + penulis);
        System.out.println("Tahun Terbit: " + tahunTerbit);
    }

    public static void main(String []args){
        quizbuku b1 = new quizbuku("Algoritma", "Kia", 2024);
        quizbuku b2 = new quizbuku("Matematika", "Nopi", 2023);

        b1.tampilkanInfo();
        b2.tampilkanInfo();
    }
}