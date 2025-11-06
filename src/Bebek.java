
public class Bebek implements Terbang, Berenang {
    private String nama;
    private int kecepatan;

    public Bebek(String nama, int kecepatan) {
        this.nama = nama;
        this.kecepatan = kecepatan;
    }

    // --- Implementasi method dari interface Terbang ---
    @Override
    public void lepasLandas() {
        System.out.println(nama + " sedang lepas landas...");
    }

    @Override
    public void terbang() {
        System.out.println(nama + " terbang di udara dengan kecepatan " + kecepatan + " km/jam");
    }

    @Override
    public void mendarat() {
        // Meskipun tidak dipanggil di main, method ini wajib diimplementasikan
        System.out.println(nama + " mendarat dengan cepat.");
    }

    // --- Implementasi method dari interface Berenang ---
    @Override
    public void berenang() {
        System.out.println(nama + " sedang berenang di permukaan air");
    }

    @Override
    public void menyelam() {
        System.out.println(nama + " menyelam dengan kedalaman 2 meter");
    }
}