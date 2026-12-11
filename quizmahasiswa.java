public class quizmahasiswa {
    private String nim, nama;
    private double nilaiTugas, nilaiUTS, nilaiUAS;

    public quizmahasiswa(String nim, String nama) {
        this.nim = nim;
        this.nama = nama;
    }

    public void setNilaiTugas(double n) {
        if (n >= 0 && n <= 100)
            nilaiTugas = n;
        else
            System.out.println("Nilai tugas tidak valid!");
    }

    public void setNilaiUTS(double n) {
        if (n >= 0 && n <= 100)
            nilaiUTS = n;
        else
            System.out.println("Nilai UTS tidak valid!");
    }

    public void setNilaiUAS(double n) {
        if (n >= 0 && n <= 100)
            nilaiUAS = n;
        else
            System.out.println("Nilai UAS tidak valid!");
    }

    public String getNim() {
        return nim;
    }

    public String getNama() {
        return nama;
    }

    public double getNilaiTugas() {
        return nilaiTugas;
    }

    public double getNilaiUTS() {
        return nilaiUTS;
    }

    public double getNilaiUAS() {
        return nilaiUAS;
    }

    public double hitungNilaiAkhir() {
        return nilaiTugas * 0.30 + nilaiUTS * 0.30 + nilaiUAS * 0.40;
    }

    public String tentukanStatus() {
        if (hitungNilaiAkhir() >= 60)
            return "LULUS";
        else
            return "TIDAK LULUS";
    }
}
