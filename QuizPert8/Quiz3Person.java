package QuizPert8;

class Person {
    void tampil() {
        System.out.println("Kategori    : Warga Kampus");
    }
}

class Mahasiswa extends Person {
    String nama = "Asyifa Maulidina";
    String jurusan = "Sistem Informasi";

    void tampilMahasiswa() {
        System.out.println("Nama        : " + nama);
        System.out.println("Jurusan     : " + jurusan);
    }
}

class MahasiswaAktif extends Mahasiswa {
    String status = "Mahasiswa Aktif";

    void tampilAktif() {
        System.out.println("Status      : " + status);
    }
}

class Quiz3Person {
    public static void main(String args[]) {
        MahasiswaAktif m = new MahasiswaAktif();

        m.tampil();

        m.tampilMahasiswa();

        m.tampilAktif();
    }
}