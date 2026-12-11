package Pertemuan9;

import java.util.Scanner;

public class mainbimbell {

    static int jumlahPendaftar = 0;

    public static void tampilkanData(bimbell data) {
        System.out.println("\n===== DATA PENDAFTARAN =====");
        System.out.println("Nama           : " + data.getNama());
        data.tampilkanPaket();
        System.out.println("Mata Pelajaran : " + data.getMataPelajaran());
        System.out.println("Jam Bimbel     : " + data.getJamBimbel());
        System.out.println("Harga per Bulan: Rp" + data.getHarga());
        System.out.println("Lama Belajar   : " + data.getBulan() + " bulan");
        System.out.println("Total Biaya    : Rp" + data.hitungBiaya());
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String ulang = "y";

        while (ulang.equalsIgnoreCase("y")) {

            System.out.print("Nama peserta: ");
            String nama = input.nextLine();

            System.out.println("\nPilihan Paket:");
            System.out.println("1. Reguler - Rp150000");
            System.out.println("2. Intensif - Rp250000");

            System.out.print("Pilih paket: ");
            int pilih = input.nextInt();

            String paket;
            int harga;

            if (pilih == 1) {
                paket = "Reguler";
                harga = 150000;
            } else if (pilih == 2) {
                paket = "Intensif";
                harga = 250000;
            } else {
                System.out.println("Pilihan tidak tersedia!");
                input.close();
                return;
            }

            System.out.print("Jumlah bulan: ");
            int bulan = input.nextInt();

            System.out.println("\nPilihan Mata Pelajaran:");
            System.out.println("1. Matematika");
            System.out.println("2. Bahasa Inggris");
            System.out.println("3. Bahasa Indonesia");
            System.out.println("4. IPA");
            System.out.println("5. IPS");

            System.out.print("Pilih mata pelajaran: ");
            int pilihMapel = input.nextInt();

            String mataPelajaran;

            if (pilihMapel == 1) {
                mataPelajaran = "Matematika";
            } else if (pilihMapel == 2) {
                mataPelajaran = "Bahasa Inggris";
            } else if (pilihMapel == 3) {
                mataPelajaran = "Bahasa Indonesia";
            } else if (pilihMapel == 4) {
                mataPelajaran = "IPA";
            } else if (pilihMapel == 5) {
                mataPelajaran = "IPS";
            } else {
                System.out.println("Pilihan tidak tersedia!");
                input.close();
                return;
            }

            System.out.println("\nPilihan Jam Bimbel:");
            System.out.println("1. 08.00 - 10.00");
            System.out.println("2. 10.00 - 12.00");
            System.out.println("3. 13.00 - 15.00");
            System.out.println("4. 15.00 - 17.00");

            System.out.print("Pilih jam bimbel: ");
            int pilihJam = input.nextInt();

            String jamBimbel;

            if (pilihJam == 1) {
                jamBimbel = "08.00 - 10.00";
            } else if (pilihJam == 2) {
                jamBimbel = "10.00 - 12.00";
            } else if (pilihJam == 3) {
                jamBimbel = "13.00 - 15.00";
            } else if (pilihJam == 4) {
                jamBimbel = "15.00 - 17.00";
            } else {
                System.out.println("Pilihan tidak tersedia!");
                input.close();
                return;
            }

            bimbell data;

            if (pilih == 1) {
                data = new PaketReguler (nama, paket, harga, bulan,
                                        mataPelajaran, jamBimbel);
            } else {
                data = new PaketIntensif(nama, paket, harga, bulan,
                                         mataPelajaran, jamBimbel);
            }

            data.setNama(nama);
            data.setPaket(paket);
            data.setHarga(harga);
            data.setBulan(bulan);
            data.setMataPelajaran(mataPelajaran);
            data.setJamBimbel(jamBimbel);

            jumlahPendaftar++;

            tampilkanData(data);

            System.out.println("Jumlah pendaftar : " + jumlahPendaftar);

            System.out.print("\nIngin daftar lagi? (y/n): ");
            ulang = input.next();
            input.nextLine();
        }

        input.close();
    }
}
