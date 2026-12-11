package Pertemuan8;

class Fruits {
    void tampil() {
        System.out.println("=== Kategori Buah-buahan ===");
    }
}

class Apel extends Fruits {
    String nama = "Apel";
    String warna = "Merah";
    String rasa = "Manis";

    void tampilApel() {
        System.out.println("Nama Buah : " + nama);
        System.out.println("Warna     : " + warna);
        System.out.println("Rasa      : " + rasa);
    }
}

class Mangga extends Fruits {
    String nama = "Mangga";
    String warna = "Hijau Kekuningan";
    String rasa = "Manis Segar";

    void tampilMangga() {
        System.out.println("Nama Buah : " + nama);
        System.out.println("Warna     : " + warna);
        System.out.println("Rasa      : " + rasa);
    }
}

class Quiz2Fruits {
    public static void main(String args[]) {
        Apel a = new Apel();
        a.tampil();
        a.tampilApel();

        System.out.println();

        Mangga m = new Mangga();
        m.tampil();
        m.tampilMangga();
    }
}
