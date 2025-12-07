public class PaymentTest {

    public static void main(String[] args) {

        int saldoAwal = 150000;
        int nominalPembayaran = 50000;
        String layanan = "OVO";

        System.out.println("=== PROGRAM SISTEM PEMBAYARAN (E-WALLET) ===");
        System.out.println("Saldo awal: " + saldoAwal);
        System.out.println("Memproses pembayaran sebesar " + nominalPembayaran + "...");

        System.out.println();

        EWalletPayment eWallet =
                new EWalletPayment(layanan, saldoAwal, nominalPembayaran);

        eWallet.processPayment();

        System.out.println("Sisa saldo: " + (int) eWallet.getBalance());
        System.out.println(eWallet.getPaymentDetails());
    }
}
