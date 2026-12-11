package Pertemuan7;

public class CallingSequence {
    public static void main(String[] args) {
        System.out.println("Program dimulai");
        pendaftaran();

        System.out.println("Program selesai");
    }

    static void pendaftaran() {
        System.out.println("Method pendaftaran dimulai");
        tampilData();

        System.out.println("Method pendaftaran selesai");
        return;
    }

    static void tampilData() {
        System.out.println("Menampilkan data pendaftaran bimbel");
        return;
    }
}
