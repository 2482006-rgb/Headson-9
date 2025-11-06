
public class PegawaiTetap extends Pegawai {
    private double bonusTahunan;

    public PegawaiTetap(String nama, double gajiPokok, double bonusTahunan) {
        // Memanggil constructor dari superclass (Pegawai) untuk menginisialisasi nama dan gajiPokok
        super(nama, gajiPokok);
        this.bonusTahunan = bonusTahunan;
    }

    @Override
    public void tampilkanInfo() {
        // Mengoverride method tampilkanInfo() untuk menambahkan logika spesifik PegawaiTetap
        System.out.println("Pegawai Tetap: " + nama);
        System.out.printf("Gaji Pokok: Rp %.1f\n", gajiPokok);
        System.out.printf("Bonus Tahunan: Rp %.1f\n", bonusTahunan);
        double totalGaji = gajiPokok + bonusTahunan;
        System.out.printf("Total Gaji: Rp %.1f\n", totalGaji);
    }
}