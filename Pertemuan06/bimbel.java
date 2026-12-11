package Pertemuan6;

public class bimbel {
    private String nama;
    private String paket;
    private int harga;
    private int bulan;

    public bimbel() {
        nama = "";
        paket = "";
        harga = 0;
        bulan = 0;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setPaket(String paket) {
        this.paket = paket;
    }

    public void setHarga(int harga) {
        this.harga = harga;
    }

    public void setBulan(int bulan) {
        this.bulan = bulan;
    }

    public String getNama() {
        return nama;
    }

    public String getPaket() {
        return paket;
    }

    public int getHarga() {
        return harga;
    }

    public int getBulan() {
        return bulan;
    }

    public int hitungBiaya() {
        return harga * bulan;
    }
}
