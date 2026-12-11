import java.util.Scanner;

public class mainmahasiswa {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("===INPUTKKAN NILAI===");
        System.out.print("Masukkan NIM: ");
        String nim = input.nextLine();

        System.out.print("Masukkan Nama: ");
        String nama = input.nextLine();

        quizmahasiswa m = new quizmahasiswa(nim, nama);

        System.out.print("Nilai Tugas: ");
        m.setNilaiTugas(input.nextDouble());

        System.out.print("Nilai UTS: ");
        m.setNilaiUTS(input.nextDouble());

        System.out.print("Nilai UAS: ");
        m.setNilaiUAS(input.nextDouble());

        System.out.println("\n===HASIL PENILAIAN MAHASISWA===");
        System.out.println("NIM                        : " + m.getNim());
        System.out.println("Nama                       : " + m.getNama());
        System.out.printf("Nilai Tugas                : %.0f%n", m.getNilaiTugas());
        System.out.printf("Nilai UTS                  : %.0f%n", m.getNilaiUTS());
        System.out.printf("Nilai UAS                  : %.0f%n", m.getNilaiUAS());
        System.out.printf("Nilai Akhir                : %.2f%n", m.hitungNilaiAkhir());
        System.out.println("Status                     : " + m.tentukanStatus());

        input.close();
    }
}
