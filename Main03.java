import java.util.Scanner; // Digunakan untuk input dari user

public class Main03 {

    // ================= CLASS MAHASISWA =================
    static class Mahasiswa {
        String nim, nama, prodi;

        public Mahasiswa(String nim, String nama, String prodi) {
            this.nim = nim;
            this.nama = nama;
            this.prodi = prodi;
        }

        public void tampil() {
            System.out.println("NIM: " + nim + " | Nama: " + nama + " | Prodi: " + prodi);
        }
    }

    // ================= CLASS BUKU =================
    static class Buku {
        String kode, judul;
        int tahun;

        public Buku(String kode, String judul, int tahun) {
            this.kode = kode;
            this.judul = judul;
            this.tahun = tahun;
        }

        public void tampil() {
            System.out.println("Kode: " + kode + " | Judul: " + judul + " | Tahun: " + tahun);
        }
    }

    // ================= CLASS PEMINJAMAN =================
    static class Peminjaman {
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

        public void tampil() {
            System.out.println(
                mhs.nama + " | " + buku.judul +
                " | Lama: " + lama +
                " | Terlambat: " + terlambat +
                " | Denda: " + denda
            );
        }
    }

    // ================= MAIN PROGRAM =================
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // DATA MAHASISWA
        Mahasiswa[] mhs = {
            new Mahasiswa("22001", "Andi", "Teknik Informatika"),
            new Mahasiswa("22002", "Budi", "Teknik Informatika"),
            new Mahasiswa("22003", "Citra", "Sistem Informasi Bisnis")
        };

        // DATA BUKU
        Buku[] buku = {
            new Buku("B001", "Algoritma", 2020),
            new Buku("B002", "Basis Data", 2019),
            new Buku("B003", "Pemrograman", 2021),
            new Buku("B004", "Fisika", 2024)
        };

        // DATA PEMINJAMAN
        Peminjaman[] pinjam = {
            new Peminjaman(mhs[0], buku[0], 7),
            new Peminjaman(mhs[1], buku[1], 3),
            new Peminjaman(mhs[2], buku[2], 10),
            new Peminjaman(mhs[2], buku[3], 6),
            new Peminjaman(mhs[0], buku[1], 4)
        };

        int pilih = -1;

        do {
            System.out.println("\n=== SISTEM PEMINJAMAN RUANG BACA JTI ===");
            System.out.println("1. Tampilkan Mahasiswa");
            System.out.println("2. Tampilkan Buku");
            System.out.println("3. Tampilkan Peminjaman");
            System.out.println("4. Sorting Denda (Insertion Sort)");
            System.out.println("5. Cari NIM (Binary Search)");
            System.out.println("6. Cari Nama Mahasiswa");
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");

            if (!sc.hasNextInt()) {
                System.out.println("Input harus angka!");
                sc.next();
                continue;
            }

            pilih = sc.nextInt();

            switch (pilih) {

                case 1:
                    for (Mahasiswa m : mhs) m.tampil();
                    break;

                case 2:
                    for (Buku b : buku) b.tampil();
                    break;

                case 3:
                    for (Peminjaman p : pinjam) p.tampil();
                    break;

                // ================= INSERTION SORT DENDa =================
                case 4:
                    for (int i = 1; i < pinjam.length; i++) {
                        Peminjaman key = pinjam[i];
                        int j = i - 1;

                        while (j >= 0 && pinjam[j].denda < key.denda) {
                            pinjam[j + 1] = pinjam[j];
                            j--;
                        }

                        pinjam[j + 1] = key;
                    }

                    System.out.println("\nSetelah diurutkan:");
                    for (Peminjaman p : pinjam) p.tampil();
                    break;

                // ================= BINARY SEARCH NIM =================
                case 5:
                    sc.nextLine();
                    System.out.print("Masukkan NIM: ");
                    String cari = sc.nextLine();

                    // sorting NIM
                    for (int i = 0; i < pinjam.length - 1; i++) {
                        for (int j = 0; j < pinjam.length - i - 1; j++) {
                            if (pinjam[j].mhs.nim.compareTo(pinjam[j + 1].mhs.nim) > 0) {
                                Peminjaman temp = pinjam[j];
                                pinjam[j] = pinjam[j + 1];
                                pinjam[j + 1] = temp;
                            }
                        }
                    }

                    int kiri = 0, kanan = pinjam.length - 1;
                    boolean ketemu = false;
                    int posisi = -1;

                    while (kiri <= kanan && !ketemu) {
                        int tengah = (kiri + kanan) / 2;

                        int banding = pinjam[tengah].mhs.nim.compareTo(cari);

                        if (banding == 0) {
                            ketemu = true;
                            posisi = tengah;
                        } else if (banding < 0) {
                            kiri = tengah + 1;
                        } else {
                            kanan = tengah - 1;
                        }
                    }

                    if (ketemu) {
                        pinjam[posisi].tampil();
                    } else {
                        System.out.println("Data tidak ditemukan");
                    }
                    break;

                // ================= CARI NAMA (SEQUENTIAL SEARCH) =================
                case 6:
                    sc.nextLine();
                    System.out.print("Masukkan Nama Mahasiswa: ");
                    String cariNama = sc.nextLine().toLowerCase();

                    boolean ditemukan = false;

                    for (Peminjaman p : pinjam) {
                        if (p.mhs.nama.toLowerCase().contains(cariNama)) {
                            p.tampil();
                            ditemukan = true;
                        }
                    }

                    if (!ditemukan) {
                        System.out.println("Data tidak ditemukan");
                    }
                    break;

                case 0:
                    System.out.println("Program selesai.");
                    break;

                default:
                    System.out.println("Menu tidak tersedia!");
            }

        } while (pilih != 0);

        sc.close();
    }
}