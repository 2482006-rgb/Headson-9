

public class TransferBank implements Pembayaran {
    private String nomorRekening;

    public TransferBank(String nomorRekening) {
        this.nomorRekening = nomorRekening;
    }

    @Override
    public String getTipePembayaran() {
        return "Bank Transfer";
    }

    @Override
    public String getNamaMetode() {
        return "Bank Transfer";
    }
}