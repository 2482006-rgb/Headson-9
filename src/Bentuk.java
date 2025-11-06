

public abstract class Bentuk {
    public abstract double hitungLuas();
    public abstract double hitungKeliling();

    // Method ini akan dioverride oleh subclass
    public void tampilkanInfo() {
        System.out.println("Bentuk: " + this.getClass().getSimpleName());
    }
}