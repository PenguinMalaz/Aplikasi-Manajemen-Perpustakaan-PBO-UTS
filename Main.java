import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    // Deklarasi list untuk menyimpan data
    private static List<Buku> daftarBuku = new ArrayList<>();
    private static List<Anggota> daftarAnggota = new ArrayList<>();
    private static List<Peminjaman> daftarPeminjaman = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        int pilihan;
        do {
            tampilkanMenu();
            System.out.print("Masukkan pilihan: ");
            if (scanner.hasNextInt()) {
                pilihan = scanner.nextInt();
                scanner.nextLine();
                prosesPilihan(pilihan);
            } else {
                System.out.println("Input tidak valid. Silakan masukkan angka.");
                scanner.nextLine();
                pilihan = 0;
            }
        } while (pilihan != 6);
    }

    // Method untuk menampilkan menu
    private static void tampilkanMenu() {
        System.out.println("\n==== APLIKASI MANAJEMEN PERPUSTAKAAN ====");
        System.out.println("1. Tambah data");
        System.out.println("2. Tampilkan data");
        System.out.println("3. Cari data");
        System.out.println("4. Peminjaman"); // Ubah data
        System.out.println("5. Cek status data");
        System.out.println("6. Keluar dari program");
        System.out.println("==========================================");
    }
    
    // Method untuk memproses pilihan menu
    private static void prosesPilihan(int pilihan) {
        switch (pilihan) {
            case 1:
                _tambahData();
                break;
            case 2:
                _tampilkanData();
                break;
            case 3:
                _cariData();
                break;
            case 4:
                _Peminjaman();
                break;
            case 5:
                _cekStatusData();
                break;
            case 6:
                System.out.println("Terima kasih, program berakhir.");
                break;
            default:
                System.out.println("Pilihan tidak dikenal.");
        }
    }
    
    // Method untuk menambah data
    private static void _tambahData() {
        System.out.println("\n--- Tambah Data ---");
        System.out.println("1. Tambah Anggota");
        System.out.println("2. Tambah Buku Fiksi");
        System.out.println("3. Tambah Buku Non-Fiksi");
        System.out.print("Pilih: ");
        int pilihTambah = scanner.nextInt();
        scanner.nextLine();
        
        
        
        if (pilihTambah == 1) {
            // Penambahan anggota
            // Penginputan
            System.out.print("Masukkan NIM: ");
            String nim = scanner.nextLine();
            System.out.print("Masukkan Nama: ");
            String nama = scanner.nextLine();
            
            // Masukan ke dalam list daftar anggota
            daftarAnggota.add(new Anggota(nim, nama));
            System.out.println("Anggota berhasil ditambahkan!");

        } else if (pilihTambah == 2) {
            // Penambahan buku fiksi
            _inputBuku("fiksi");

        } else if (pilihTambah == 3) {
            // Penambahan buku non-fiksi
            _inputBuku("non-fiksi");
        }
    }
    
    // Method untuk input buku
    private static void _inputBuku(String jenisBuku){
        System.out.print("Masukkan Kode: ");
        String id = scanner.nextLine();
        System.out.print("Masukkan Judul: ");
        String judul = scanner.nextLine();
        System.out.print("Masukkan Pengarang: ");
        String pengarang = scanner.nextLine();

        if (jenisBuku == "fiksi") {
            // Penginputan
            System.out.print("Masukkan Genre: ");
            String genre = scanner.nextLine();

            // Masukan ke dalam list daftar buku
            daftarBuku.add(new BukuFiksi(id, judul, pengarang, genre));
            System.out.println("Buku Fiksi berhasil ditambahkan!");
            
        } else if(jenisBuku == "non-fiksi"){
            // Penginputan
            System.out.print("Masukkan Bidang: ");
            String bidang = scanner.nextLine();
            

            // Masukan ke dalam list daftar buku
            daftarBuku.add(new BukuNonFiksi(id, judul, pengarang, bidang));
            System.out.println("Buku Non-Fiksi berhasil ditambahkan!");
        }
    }

    // Method untuk menampilkan data
    private static void _tampilkanData() {
        System.out.println("\n--- DATA ANGGOTA ---");
        if (daftarAnggota.isEmpty()) {
            System.out.println("Belum ada data Anggota.");
        }
        for (Anggota a : daftarAnggota) {
            a.infoAnggota();
        }
        
        System.out.println("\n--- DATA BUKU ---");
        if (daftarBuku.isEmpty()) {
            System.out.println("Belum ada data Buku.");
        }
        for (Buku b : daftarBuku) {
            b.infoBuku();
        }
        
        System.out.println("\n--- DATA PEMINJAMAN AKTIF ---");
        if (daftarPeminjaman.isEmpty()) {
            System.out.println("Belum ada peminjaman.");
        }
        for (Peminjaman p : daftarPeminjaman) {
            p.displayPeminjaman();
        }
    }
    
    // Method untuk mencari data
    private static void _cariData() {
        System.out.println("\n--- Cari Data ---");
        System.out.print("Masukkan Kode Buku atau NIM Anggota yang dicari: ");
        String key = scanner.nextLine();
        
        boolean found = false;
        
        // Cari Buku
        for (Buku b : daftarBuku) {
            if (b.getKodeBuku().equalsIgnoreCase(key)) {
                System.out.println("\nBuku ditemukan:");
                b.infoBuku();
                b.cekKetersediaan(true);
                found = true;
            }
        }
        
        // Cari Anggota
        for (Anggota a : daftarAnggota) {
            if (a.getNim().equalsIgnoreCase(key)) {
                System.out.println("\nAnggota ditemukan:");
                a.infoAnggota();
                found = true;
            }
        }
        
        if (!found) {
            System.out.println("Data dengan ID " + key + " tidak ditemukan.");
        }
    }
    
    // Method untuk peminjaman
    private static void _Peminjaman() {
        System.out.println("\n--- Peminjaman ---");
        System.out.println("1. Tambah Peminjaman");
        System.out.println("2. Kembalikan Buku");
        System.out.print("Pilih: ");
        int pilih = scanner.nextInt();
        scanner.nextLine();
        
        if (pilih == 1) {
            // Tambah Peminjaman
            System.out.print("NIM Anggota: ");
            String nim = scanner.nextLine();
            System.out.print("Kode Buku: ");
            String kode = scanner.nextLine();
            
            Anggota anggota = null;
            for (Anggota a : daftarAnggota) {
                if (a.getNim().equalsIgnoreCase(nim)) {
                    anggota = a;
                    break;
                }
            }
            
            Buku buku = null;
            for (Buku b : daftarBuku) {
                if (b.getKodeBuku().equalsIgnoreCase(kode)) {
                    buku = b;
                    break;
                }
            }
            
            if (anggota != null && buku != null && !buku.isDipinjam()) {
                Peminjaman p = new Peminjaman(anggota, buku, "21/11/2025"); 
                daftarPeminjaman.add(p);
                System.out.println("\nPeminjaman berhasil dicatat!");
                p.displayPeminjaman();
            } else if (buku != null && buku.isDipinjam()) {
                System.out.println("Gagal: Buku sedang dipinjam.");
            } else {
                System.out.println("Gagal: NIM atau Kode Buku tidak ditemukan.");
            }
            
        } else if (pilih == 2) {
            // Kembalikan Buku
            System.out.print("Masukkan Kode Buku yang dikembalikan: ");
            String kode = scanner.nextLine();
            
            Peminjaman hapusPeminjaman = null;
            for (Peminjaman p : daftarPeminjaman) {
                if (p.getBuku().getKodeBuku().equalsIgnoreCase(kode)) {
                    p.kembalikanBuku(); // Mengubah status Anggota dan Buku
                    hapusPeminjaman = p;
                    break;
                }
            }
            
            if (hapusPeminjaman != null) {
                daftarPeminjaman.remove(hapusPeminjaman);
                System.out.println("Pengembalian buku sukses.");
            } else {
                System.out.println("Gagal: Buku tidak ditemukan dalam daftar peminjaman aktif.");
            }
        }
    }
    
    // Method untuk cek status data (buku yang dipinjam)
    private static void _cekStatusData() {
        System.out.println("\n--- Cek Status Data (Buku Dipinjam) ---");
        boolean found = false;
        for (Buku b : daftarBuku) {
            if (b.isDipinjam()) {
                b.infoBuku();
                found = true;
            }
        }
        
        if (!found) {
            System.out.println("Tidak ada buku yang sedang dipinjam.");
        }
    }
}