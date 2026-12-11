
import java.util.Scanner;

public class Prisma {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double volume, koefisien, alasSegitiga, tinggiSegitiga, panjangPrisma;

        System.out.println("===Prisma===");
        System.out.print("Masukkan koefisien = ");
        koefisien = input.nextDouble();

        System.out.print("Masukkan alas segitiga = ");
        alasSegitiga = input.nextDouble();

        System.out.print("Masukkan tinggi segitiga = ");
        tinggiSegitiga = input.nextDouble();

        System.out.print("Masukkan panjang prisma = ");
        panjangPrisma = input.nextDouble();

        volume = koefisien * alasSegitiga * tinggiSegitiga * panjangPrisma;

        System.out.println("Hasilnya adalah = " + volume);
    }
}
