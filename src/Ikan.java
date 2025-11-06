

public class Ikan implements Berenang {
    private String nama;

    public Ikan(String nama) {
        this.nama = nama;
    }

    @Override
    public void berenang() {
        System.out.println(nama + " sedang berenang di permukaan air");
    }

    @Override
    public void menyelam() {
        // Meskipun tidak dipanggil di main, method ini wajib diimplementasikan
        System.out.println(nama + " menyelam untuk mencari makan.");
    }
}