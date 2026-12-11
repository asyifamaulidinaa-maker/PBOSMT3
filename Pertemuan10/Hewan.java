package Pertemuan10;

public class Hewan {
    protected String nama;

    public Hewan(String nama) {
        this.nama = nama;
    }

    public String getNama() {
        return nama;
    }

    protected void catatLogMakanan(String makanan) {
        System.out.println("[LOG INTERNAL] " + nama + " mengonsumsi makanan: " + makanan);
    }

    public void makan() {
        catatLogMakanan("makanan umum");
    }
}