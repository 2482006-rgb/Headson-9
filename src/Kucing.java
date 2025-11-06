

// Kucing adalah subclass dari Hewan. Ia wajib mengimplementasikan method bersuara().
public class Kucing extends Hewan {

    public Kucing(String nama) {
        // Memanggil constructor dari superclass (Hewan)
        super(nama);
    }

    // Implementasi method abstract dari class Hewan
    @Override
    public void bersuara() {
        System.out.println(nama + " berkata: Meong!");
    }
}