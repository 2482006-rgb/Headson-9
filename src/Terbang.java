
/**
 * Interface Terbang mendefinisikan perilaku yang bisa dilakukan oleh objek yang bisa terbang.
 * Setiap class yang implements Terbang WAJIB menyediakan implementasi untuk semua method di sini.
 */
public interface Terbang {
    void lepasLandas();
    void terbang();
    void mendarat();
}