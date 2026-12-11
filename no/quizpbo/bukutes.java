package quizpbo;

public class bukutes {
    String judul, penulis;
    int tahunTerbit;

    public bukutes(String judul, String penulis, int tahunTerbit){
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
        bukutes b1 = new bukutes("Algoritma", "Kia", 2024);
        bukutes b2 = new bukutes("Matematika", "Nopi", 2023);

        b1.tampilkanInfo();
        b2.tampilkanInfo();
    }
}