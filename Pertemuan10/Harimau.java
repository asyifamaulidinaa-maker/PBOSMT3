package Pertemuan10;

public class Harimau extends Hewan {

    public Harimau(String nama) {
        super(nama);
    }

    @Override
    public void makan() {
        super.catatLogMakanan("Daging");

        System.out.println("Makanan " + getNama() + ": Daging");
    }
}