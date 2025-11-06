

public class Pegawai {
    protected String nama;
    protected double gajiPokok;

    public Pegawai(String nama, double gajiPokok) {
        this.nama = nama;
        this.gajiPokok = gajiPokok;
    }

    public void tampilkanInfo() {
        System.out.println("Nama Pegawai: " + nama);
        System.out.printf("Gaji Pokok: Rp %.1f\n", gajiPokok);
    }
}