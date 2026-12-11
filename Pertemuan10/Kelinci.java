package Pertemuan10;

public class Kelinci extends Hewan {

    public Kelinci(String nama) {
        super(nama);
    }

    @Override
    public void makan() {
        super.catatLogMakanan("Wortel dan Rumput");

        System.out.println("Makanan " + getNama() + ": Wortel dan Rumput");
    }
}