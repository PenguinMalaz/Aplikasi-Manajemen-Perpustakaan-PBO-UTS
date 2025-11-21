// File: Buku.java
public class Buku {
    private String kodeBuku;
    private String judul;
    private String pengarang;
    private boolean isDipinjam;
    
    // constructor buku
    public Buku(String kodeBuku, String judul, String pengarang) {
        this.kodeBuku = kodeBuku;
        this.judul = judul;
        this.pengarang = pengarang;
        this.isDipinjam = false;
    }

    // getter kode buku
    public String getKodeBuku() {
        return kodeBuku;
    }

    // getter judul buku
    public String getJudul() {
        return judul;
    }

    // getter pengarang buku
    public String getPengarang() {
        return pengarang;
    }

    // setter judul buku
    public void setJudul(String judul) {
        this.judul = judul;
    }

    // getter status peminjaman
    public boolean isDipinjam() {
        return isDipinjam;
    }

    // Setter khusus untuk status
    public void setIsDipinjam(boolean isDipinjam) {
        this.isDipinjam = isDipinjam;
    }
    
    // Method menampilkan informasi buku
    public void infoBuku() {
        System.out.println("  Kode: " + kodeBuku);
        System.out.println("  Judul: " + judul);
        System.out.println("  Pengarang: " + pengarang);
        System.out.println("  Status: " + (isDipinjam ? "Dipinjam" : "Tersedia"));
    }
    
    // Method Overriding
    public void cekKetersediaan(boolean cetak) {
        if(cetak) {
            System.out.println("Ketersediaan Buku " + judul + ": " + (isDipinjam ? "TIDAK TERSEDIA" : "TERSEDIA"));
        }
    }
}