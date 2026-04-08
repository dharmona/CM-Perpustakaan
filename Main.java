import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Data Awal Mahasiswa [cite: 32]
        Mahasiswa18[] daftarMhs = {
            new Mahasiswa18("22001", "Andi", "Teknik Informatika"),
            new Mahasiswa18("22002", "Budi", "Teknik Informatika"),
            new Mahasiswa18("22003", "Citra", "Sistem Informasi Bisnis")
        };

        // Data Awal Buku [cite: 34]
        Buku18[] daftarBuku = {
            new Buku18("B001", "Algoritma", 2020),
            new Buku18("B002", "Basis Data", 2019),
            new Buku18("B003", "Pemrograman", 2021),
            new Buku18("B004", "Fisika", 2024)
        };

        // Data Awal Peminjaman (Array of Object) [cite: 36]
        Peminjaman18[] listPinjam = {
            new Peminjaman18(daftarMhs[0], daftarBuku[0], 7),
            new Peminjaman18(daftarMhs[1], daftarBuku[1], 3),
            new Peminjaman18(daftarMhs[2], daftarBuku[2], 10),
            new Peminjaman18(daftarMhs[2], daftarBuku[3], 6),
            new Peminjaman18(daftarMhs[0], daftarBuku[1], 4)
        };

        Scanner sc = new Scanner(System.in);
        int pilih;

        do {
            System.out.println("\n=== SISTEM PEMINJAMAN RUANG BACA JTI ===");
            System.out.println("1. Tampilkan Mahasiswa\n2. Tampilkan Buku\n3. Tampilkan Peminjaman");
            System.out.println("4. Urutkan Berdasarkan Denda\n5. Cari Berdasarkan NIM\n0. Keluar");
            System.out.print("Pilih: ");
            pilih = sc.nextInt();
            sc.nextLine(); 

            switch (pilih) {
                case 1:
                    System.out.println("\nDaftar Mahasiswa:");
                    for (Mahasiswa18 m : daftarMhs) m.tampilMahasiswa();
                    break;
                case 2:
                    System.out.println("\nDaftar Buku:");
                    for (Buku18 b : daftarBuku) b.tampilBuku();
                    break;
                case 3:
                    System.out.println("\nData Peminjaman:");
                    for (Peminjaman18 p : listPinjam) p.tampilPeminjaman();
                    break;
                case 4:
                    // Insertion Sort - Denda Terbesar (Descending) 
                    for (int i = 1; i < listPinjam.length; i++) {
                        Peminjaman18 temp = listPinjam[i];
                        int j = i - 1;
                        while (j >= 0 && listPinjam[j].denda < temp.denda) {
                            listPinjam[j + 1] = listPinjam[j];
                            j--;
                        }
                        listPinjam[j + 1] = temp;
                    }
                    System.out.println("\nSetelah diurutkan (Denda terbesar):");
                    for (Peminjaman18 p : listPinjam) p.tampilPeminjaman();
                    break;
                case 5:
                    // Binary Search berdasarkan NIM 
                    // Syarat Binary Search: Data harus urut berdasarkan key (NIM)
                    System.out.print("Masukkan NIM: ");
                    String cariNim = sc.nextLine();
                    
                    // Sorting NIM terlebih dahulu secara internal untuk Binary Search
                    for (int i = 0; i < listPinjam.length - 1; i++) {
                        for (int j = 0; j < listPinjam.length - i - 1; j++) {
                            if (listPinjam[j].mhs.nim.compareTo(listPinjam[j+1].mhs.nim) > 0) {
                                Peminjaman18 t = listPinjam[j];
                                listPinjam[j] = listPinjam[j+1];
                                listPinjam[j+1] = t;
                            }
                        }
                    }

                    int low = 0, high = listPinjam.length - 1;
                    boolean ditemukan = false;
                    while (low <= high) {
                        int mid = (low + high) / 2;
                        if (listPinjam[mid].mhs.nim.equals(cariNim)) {
                            listPinjam[mid].tampilPeminjaman();
                            ditemukan = true;
                            // Melanjutkan loop jika ada satu NIM meminjam beberapa buku
                            int k = mid - 1;
                            while(k >= 0 && listPinjam[k].mhs.nim.equals(cariNim)) {
                                listPinjam[k--].tampilPeminjaman();
                            }
                            k = mid + 1;
                            while(k < listPinjam.length && listPinjam[k].mhs.nim.equals(cariNim)) {
                                listPinjam[k++].tampilPeminjaman();
                            }
                            break;
                        } else if (listPinjam[mid].mhs.nim.compareTo(cariNim) < 0) {
                            low = mid + 1;
                        } else {
                            high = mid - 1;
                        }
                    }
                    if (!ditemukan) System.out.println("Data NIM tidak ditemukan.");
                    break;
            }
        } while (pilih != 0);
        
        sc.close();
    }
}