public class Peminjaman18 {
    Mahasiswa18 mhs;
    Buku18 buku;
    int lamaPinjam;
    int batasPinjam = 5; // Ketentuan batas 5 hari
    int terlambat;
    int denda;

    public Peminjaman18(Mahasiswa18 mhs, Buku18 buku, int lamaPinjam) {
        this.mhs = mhs;
        this.buku = buku;
        this.lamaPinjam = lamaPinjam;
        hitungDenda();
    }

    public void hitungDenda() {
        if (lamaPinjam > batasPinjam) {
            terlambat = lamaPinjam - batasPinjam;
            denda = terlambat * 2000; // Denda Rp 2.000 per hari
        } else {
            terlambat = 0;
            denda = 0; // Jika tidak terlambat, denda = 0
        }
    }

    public void tampilPeminjaman() {
        System.out.println(mhs.nama + " | " + buku.judul + " | Lama: " + lamaPinjam + 
                           " | Terlambat: " + terlambat + " | Denda: " + denda);
    }
}