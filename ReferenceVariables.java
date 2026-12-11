public class ReferenceVariables{

    public static void main(String[] args) {
        int harga1 = 150000;
        int harga2 = harga1;

        harga2 = 250000;

        System.out.println("Harga 1: Rp" + harga1);
        System.out.println("Harga 2: Rp" + harga2);
        System.out.println();

        PaketBimbel paket1 = new PaketBimbel("Reguler");
        PaketBimbel paket2 = paket1;

        paket2.namaPaket = "Intensif";

        System.out.println("Paket melalui paket1: " + paket1.namaPaket);
        System.out.println("Paket melalui paket2: " + paket2.namaPaket);

        tampilPaket(paket1, paket2);
    }

    static void tampilPaket(PaketBimbel data1, PaketBimbel data2) {
        System.out.println("\nMethod tampilPaket dijalankan");
        System.out.println("Data 1: " + data1.namaPaket);
        System.out.println("Data 2: " + data2.namaPaket);
    }
}

class PaketBimbel {

    String namaPaket;

    PaketBimbel(String namaPaket) {
        this.namaPaket = namaPaket;
    }
}