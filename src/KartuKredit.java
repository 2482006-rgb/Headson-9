

public class KartuKredit implements Pembayaran {
    private String nomorKartu;

    public KartuKredit(String nomorKartu) {
        this.nomorKartu = nomorKartu;
    }

    @Override
    public String getTipePembayaran() {
        return "Credit Card";
    }

    @Override
    public String getNamaMetode() {
        return "Credit Card";
    }
}