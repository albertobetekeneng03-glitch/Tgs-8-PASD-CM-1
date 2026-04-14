public class Peminjaman {
    Mahasiswa mhs;
    Buku buku;
    int lama, terlambat, denda;

    public Peminjaman(Mahasiswa mhs, Buku buku, int lama) {
        this.mhs = mhs;
        this.buku = buku;
        this.lama = lama;
        hitungDenda();
    }

    void hitungDenda() {
        if (lama > 5) {
            terlambat = lama - 5;
            denda = terlambat * 2000;
        } else {
            terlambat = 0;
            denda = 0;
        }
    }

    void tampil() {
        System.out.println(mhs.nama + " | " + buku.judul + " | Lama: " + lama + " | Terlambat: " + terlambat + " | Denda: " + denda);
    }
}