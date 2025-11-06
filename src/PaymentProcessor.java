

public class PaymentProcessor {
    public void proses(Pembayaran payment, double jumlah) {
        // Kita menggunakan method dari interface untuk berinteraksi dengan objek
        System.out.println("Processing " + payment.getTipePembayaran() + " payment: Rp " + jumlah);
        System.out.println("Payment successful via " + payment.getNamaMetode());
    }
}