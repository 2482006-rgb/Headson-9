
// Abstract class tidak bisa dibuatkan object langsung.
// Ia berfungsi sebagai kerangka dasar (blueprint) untuk class lain.
public abstract class Hewan {
    protected String nama;

    public Hewan(String nama) {
        this.nama = nama;
    }

    // Abstract method: method ini hanya didefinisikan signature-nya,
    // tidak ada implementasinya. Subclass WAJIB mengoverride method ini.
    public abstract void bersuara();

    // Concrete method: method ini sudah memiliki implementasi.
    // Semua subclass akan mewarisi method ini dan bisa langsung digunakan.
    // Ini menunjukkan salah satu keuntungan abstraction: code reuse.
    public void makan() {
        System.out.println(nama + " sedang makan");
    }

    public void tidur() {
        System.out.println(nama + " sedang tidur");
    }
}