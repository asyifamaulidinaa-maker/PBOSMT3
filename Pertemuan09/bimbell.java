package Pertemuan9;

public class bimbell {
    private String nama;
    private String paket;
    private int harga;
    private int bulan;
    private String mataPelajaran;
    private String jamBimbel;

    public bimbell(String nama, String paket, int harga, int bulan,
                   String mataPelajaran, String jamBimbel) {
        this.nama = nama;
        this.paket = paket;
        this.harga = harga;
        this.bulan = bulan;
        this.mataPelajaran = mataPelajaran;
        this.jamBimbel = jamBimbel;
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

    public void setMataPelajaran(String mataPelajaran) {
        this.mataPelajaran = mataPelajaran;
    }

    public void setJamBimbel(String jamBimbel) {
        this.jamBimbel = jamBimbel;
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

    public String getMataPelajaran() {
        return mataPelajaran;
    }

    public String getJamBimbel() {
        return jamBimbel;
    }

    public int hitungBiaya() {
        return harga * bulan;
    }

    // Method untuk polimorfisme
    public void tampilkanPaket() {
        System.out.println("Paket Bimbel: " + getPaket());
    }
}
