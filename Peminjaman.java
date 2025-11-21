public class Peminjaman {
    private Anggota anggota; 
    private Buku buku;
    private String tanggalPinjam;
    
    // Constructor Peminjaman
    public Peminjaman(Anggota anggota, Buku buku, String tanggalPinjam) {
        this.anggota = anggota;
        this.buku = buku;
        this.tanggalPinjam = tanggalPinjam;
        
        // Peminjaman mengelola Anggota dan Buku
        anggota.pinjamBuku();
        buku.setIsDipinjam(true);
    }

    // Getter anggota
    public Anggota getAnggota() {
        return anggota;
    }

    // Getter buku
    public Buku getBuku() {
        return buku;
    }
    
    // Method untuk menampilkan data peminjaman
    public void displayPeminjaman() {
        System.out.println("\n--- Detail Peminjaman ---");
        System.out.println("Tanggal Pinjam: " + tanggalPinjam);
        System.out.println("Data Anggota:");
        anggota.infoAnggota();
        System.out.println("Data Buku:");
        buku.infoBuku();
    }
    
    // Method simulasi pengembalian buku
    public void kembalikanBuku() {
        anggota.kembaliBuku();
        buku.setIsDipinjam(false);
        System.out.println("\n*** Peminjaman oleh " + anggota.getNama() + " (Buku: " + buku.getJudul() + ") telah selesai.");
    }
}