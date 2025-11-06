
public class Product {
    private String name;
    private double price;
    private int stock;

    // Constructor 1: Hanya nama
    public Product(String name) {
        // Memanggil constructor lain di dalam class yang sama (constructor chaining)
        this(name, 0.0, 0);
    }

    // Constructor 2: Nama dan harga
    public Product(String name, double price) {
        this(name, price, 0);
    }

    // Constructor 3: Nama, harga, dan stok (constructor utama)
    public Product(String name, double price, int stock) {
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    public void tampilkanInfo() {
        System.out.printf("Product: %s | Price: Rp %.1f | Stock: %d\n", name, price, stock);
    }
}