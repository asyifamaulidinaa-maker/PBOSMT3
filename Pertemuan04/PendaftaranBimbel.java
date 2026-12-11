package Pertemuan4;

import java.util.Scanner;

public class PendaftaranBimbel {

    static Scanner input = new Scanner(System.in);

    static String nama;
    static int umur;
    static String paket;
    static int harga;

    public static void cetakPendaftaran(String nama, int umur, String paket, int harga) {

        System.out.println("\n==============================");
        System.out.println("     DATA PENDAFTARAN BIMBEL");
        System.out.println("==============================");
        System.out.println("Nama Lengkap : " + nama);
        System.out.println("Umur         : " + umur);
        System.out.println("Paket Bimbel : " + paket);
        System.out.println("Harga        : Rp" + harga);
        System.out.println("Pendaftaran berhasil!");
    }

    public static void main(String[] args) {

        String ulang = "y";

        while (ulang.equalsIgnoreCase("y")) {

            System.out.println("\n=== SISTEM PENDAFTARAN BIMBEL ===");

            System.out.print("Masukkan nama peserta : ");
            nama = input.nextLine();

            System.out.print("Masukkan umur peserta : ");
            umur = input.nextInt();

            System.out.println("\nPilih Paket Bimbel:");
            System.out.println("1. Paket Reguler - Rp150000");
            System.out.println("2. Paket Intensif - Rp250000");
            System.out.println("3. Paket Privat - Rp350000");

            System.out.print("Masukkan pilihan : ");
            int pilihan = input.nextInt();
            input.nextLine();

            if (pilihan == 1) {
                paket = "Paket Reguler";
                harga = 150000;

            } else if (pilihan == 2) {
                paket = "Paket Intensif";
                harga = 250000;

            } else if (pilihan == 3) {
                paket = "Paket Privat";
                harga = 350000;

            } else {
                System.out.println("Pilihan paket tidak tersedia.");
                continue;
            }

            cetakPendaftaran(nama, umur, paket, harga);

            System.out.print("\nDaftar lagi? (y/n): ");
            ulang = input.nextLine();
        }

        System.out.println("\nProgram selesai.");

        input.close();
    }
}
