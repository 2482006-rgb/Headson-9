
public class HewanBiasa {
    protected String nama;

    public HewanBiasa(String nama) {
        this.nama = nama;
    }

    public void bersuara() {
        // Masalah: Suara apa yang harus dikeluarkan "hewan umum"?
        // Ini tidak spesifik dan tidak masuk akal di dunia nyata.
        System.out.println(nama + " mengeluarkan suara yang tidak jelas...");
    }

    public void makan() {
        System.out.println(nama + " sedang makan");
    }

    public void tidur() {
        System.out.println(nama + " sedang tidur");
    }
}