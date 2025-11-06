
public class EWallet implements Pembayaran {
    private String nomorHp;

    public EWallet(String nomorHp) {
        this.nomorHp = nomorHp;
    }

    @Override
    public String getTipePembayaran() {
        return "E-Wallet";
    }

    @Override
    public String getNamaMetode() {
        return "E-Wallet";
    }
}