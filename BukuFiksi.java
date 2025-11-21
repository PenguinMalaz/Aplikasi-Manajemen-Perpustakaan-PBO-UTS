public class BukuFiksi extends Buku {
    private String genre;

    // Constructor memanggil Superclass Constructor
    public BukuFiksi(String kodeBuku, String judul, String pengarang, String genre) {
        super(kodeBuku, judul, pengarang); // Memanggil constructor Superclass
        this.genre = genre;
    }

    // Getter untuk genre
    public String getGenre() {
        return genre;
    }
    
    // Method Overriding dari Superclass (Buku.java)
    @Override
    public void infoBuku() {
        super.infoBuku();
        System.out.println("  Tipe: Fiksi");
        System.out.println("  Genre: " + genre);
    }
    
    // Method rekomendasi usia
    public void rekomendasiUsia(String usia) {
        System.out.println("Direkomendasikan untuk usia: " + usia);
    }
}