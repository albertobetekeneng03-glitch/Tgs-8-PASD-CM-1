public class Buku {
    String kode, judul;
    int tahun;

    public Buku(String kode, String judul, int tahun) {
        this.kode = kode;
        this.judul = judul;
        this.tahun = tahun;
    }

    // method tampil 
    public void tampil() {
        System.out.println("Kode: " + kode + " | Judul: " + judul + " | Tahun: " + tahun);
    }
}