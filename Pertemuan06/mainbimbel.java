package Pertemuan6;

import java.util.Scanner;

public class mainbimbel {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String daftarLagi;

        System.out.println("==============================");
        System.out.println("   SISTEM PENDAFTARAN BIMBEL");
        System.out.println("==============================");

        do {
            bimbel data = new bimbel();

            System.out.println("\n--- FORM PENDAFTARAN ---");

            System.out.print("Nama peserta       : ");
            data.setNama(input.nextLine());

            System.out.println("\nPilihan Paket Bimbel:");
            System.out.println("1. Reguler - Rp150.000/bulan");
            System.out.println("2. Intensif - Rp250.000/bulan");
            System.out.print("Pilih paket (1/2) : ");

            int pilih = input.nextInt();
            input.nextLine();

            if (pilih == 1) {
                data.setPaket("Reguler");
                data.setHarga(150000);
            } else if (pilih == 2) {
                data.setPaket("Intensif");
                data.setHarga(250000);
            } else {
                System.out.println("Pilihan paket tidak tersedia.");
                System.out.print("Ingin daftar lagi? (ya/tidak): ");
                daftarLagi = input.nextLine();
                continue;
            }

            System.out.print("Jumlah bulan       : ");
            data.setBulan(input.nextInt());
            input.nextLine();

            if (data.getBulan() <= 0) {
                System.out.println("Jumlah bulan harus lebih dari 0.");
                System.out.print("Ingin daftar lagi? (ya/tidak): ");
                daftarLagi = input.nextLine();
                continue;
            }

            System.out.println("\n==============================");
            System.out.println("       DETAIL PENDAFTARAN");
            System.out.println("==============================");
            System.out.println("Nama peserta       : " + data.getNama());
            System.out.println("Paket bimbel       : " + data.getPaket());
            System.out.printf("Harga per bulan    : Rp%,d%n", data.getHarga());
            System.out.println("Jumlah bulan       : " + data.getBulan() + " bulan");
            System.out.printf("Total biaya        : Rp%,d%n", data.hitungBiaya());
            System.out.println("==============================");
            System.out.println("Pendaftaran berhasil!");
            System.out.println("==============================");

            System.out.print("\nIngin daftar lagi? (ya/tidak): ");
            daftarLagi = input.nextLine();

        } while (daftarLagi.equalsIgnoreCase("ya"));

        System.out.println("\n==============================");
        System.out.println("    TERIMA KASIH SUDAH MENDAFTAR");
        System.out.println("==============================");
        System.out.println("Semoga sukses dalam belajar!");

        input.close();
    }
}
