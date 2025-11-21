public class BukuNonFiksi extends Buku {
    private String bidang;

    // Constructor buku non-fiksi
    public BukuNonFiksi(String kodeBuku, String judul, String pengarang, String bidang) {
        super(kodeBuku, judul, pengarang); // Memanggil constructor Superclass
        this.bidang = bidang;
    }

    // Getter untuk bidang
    public String getBidang() {
        return bidang;
    }
    
    // Method Overriding dari Superclass
    @Override
    public void infoBuku() {
        super.infoBuku(); // Panggil method Superclass
        System.out.println("  Tipe: Non-Fiksi");
        System.out.println("  Bidang: " + bidang);
    }
    
    // Method ringkasan singkat
    public void ringkasanSingkat() {
        System.out.println("Buku Non-Fiksi di bidang " + bidang + " yang bermanfaat.");
    }
}