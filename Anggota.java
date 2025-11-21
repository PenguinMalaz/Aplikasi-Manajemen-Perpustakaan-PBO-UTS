public class Anggota {
    private String nim;
    private String nama;
    private int jumlahPinjam;

    // Constructor Anggota
    public Anggota(String nim, String nama) {
        this.nim = nim;
        this.nama = nama;
        this.jumlahPinjam = 0;
    }

    // Getter untuk nim
    public String getNim() {
        return nim;
    }

    // Getter untuk nama
    public String getNama() {
        return nama;
    }
    
    // Getter untuk jumlahPinjam
    public int getJumlahPinjam() {
        return jumlahPinjam;
    }

    // Method Untuk menambah jumlah pinjaman
    public void pinjamBuku() {
        this.jumlahPinjam++;
    }

    // Method Untuk mengembalikan jumlah pinjaman
    public void kembaliBuku() {
        if (this.jumlahPinjam > 0) {
            this.jumlahPinjam--;
        }
    }
    
    // Method menampilkan informasi anggota
    public void infoAnggota() {
        System.out.println("  NIM: " + nim + ", Nama: " + nama + ", Pinjaman Aktif: " + jumlahPinjam);
    }
}