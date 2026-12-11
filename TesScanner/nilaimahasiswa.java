public class nilaimahasiswa {
    private String nim, nama;
    private double tugas, uts, uas;

    public nilaimahasiswa(String nim, String nama,
                     double tugas, double uts, double uas) {
        this.nim = nim;
        this.nama = nama;
        setTugas(tugas);
        setUts(uts);
        setUas(uas);
    }

    public void setTugas(double nilai) {
        if (nilai >= 0 && nilai <= 100)
            tugas = nilai;
        else
            System.out.println("Nilai tugas tidak valid!");
    }

    public void setUts(double nilai) {
        if (nilai >= 0 && nilai <= 100)
            uts = nilai;
        else
            System.out.println("Nilai UTS tidak valid!");
    }

    public void setUas(double nilai) {
        if (nilai >= 0 && nilai <= 100)
            uas = nilai;
        else
            System.out.println("Nilai UAS tidak valid!");
    }

    public String getNim() { return nim; }
    public String getNama() { return nama; }
    public double getTugas() { return tugas; }
    public double getUts() { return uts; }
    public double getUas() { return uas; }

    public double hitungNilaiAkhir() {
        return tugas * 0.30 + uts * 0.30 + uas * 0.40;
    }

    public String tentukanStatus() {
        if (hitungNilaiAkhir() >= 60)
            return "LULUS";
        else
            return "TIDAK LULUS";
    }

    public static void main(String[] args) {
        nilaimahasiswa m = new nilaimahasiswa("2026001", "Sinta", 80, 75, 90);

        System.out.println("=== HASIL PENILAIAN MAHASISWA ===");
        System.out.println("NIM        : " + m.getNim());
        System.out.println("Nama       : " + m.getNama());
        System.out.println("Nilai Tugas: " + m.getTugas());
        System.out.println("Nilai UTS  : " + m.getUts());
        System.out.println("Nilai UAS  : " + m.getUas());
        System.out.printf("Nilai Akhir: %.2f%n", m.hitungNilaiAkhir());
        System.out.println("Status     : " + m.tentukanStatus());
    }
}
