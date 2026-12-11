package Pertemuan9;

public class PaketReguler extends bimbell {

    public PaketReguler(String nama, String paket, int harga, int bulan,
                        String mataPelajaran, String jamBimbel) {
        super(nama, paket, harga, bulan, mataPelajaran, jamBimbel);
    }

    @Override
    public void tampilkanPaket() {
        System.out.println("Paket Bimbel: Reguler");
    }
}

