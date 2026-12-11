
import java.util.Scanner;

public class mainbimbel {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String daftarLagi;

        do {
            bimbel data = new bimbel();

            System.out.print("Nama peserta: ");
            data.setNama(input.nextLine  ());

            System.out.println("\nPilihan Paket Bimbel:");
            System.out.println("1. Reguler - Rp150000");
            System.out.println("2. Intensif - Rp250000");
            System.out.print("Pilih paket: ");
            int pilih = input.nextInt();
            input.nextLine();

            if (pilih == 1) {
                data.setPaket("Reguler");
                data.setHarga(150000);
            } else if (pilih == 2) {
                data.setPaket("Intensif");
                data.setHarga(250000);
            } else {
                System.out.println("Pilihan tidak tersedia!");
                System.out.print("Ingin daftar lagi? (ya/tidak): ");
                daftarLagi = input.nextLine();
                continue;
            }

            System.out.print("Jumlah bulan: ");
            data.setBulan(input.nextInt());
            input.nextLine();

            System.out.println("\n=== Data Pendaftaran ===");
            System.out.println("Nama: " + data.getNama());
            System.out.println("Paket: " + data.getPaket());
            System.out.println("Harga per bulan: Rp" + data.getHarga());
            System.out.println("Jumlah bulan: " + data.getBulan() + " bulan");
            System.out.println("Total biaya: Rp" + data.hitungBiaya());

            System.out.print("\nIngin daftar lagi? (ya/tidak): ");
            daftarLagi = input.nextLine();

        } while (daftarLagi.equalsIgnoreCase("ya"));

        System.out.println("\nTerima kasih sudah mendaftar!");

        input.close();
    }
}
