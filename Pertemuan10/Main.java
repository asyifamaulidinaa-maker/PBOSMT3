package Pertemuan10;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan nama Kelinci: ");
        String namaKelinci = input.nextLine();

        System.out.print("Masukkan nama Harimau: ");
        String namaHarimau = input.nextLine();

        Hewan h1 = new Kelinci(namaKelinci);
        Hewan h2 = new Harimau(namaHarimau);

        System.out.println("\nMacam-macam Makanan Hewan:");

        h1.makan();
        h2.makan();

        input.close();
    }
}