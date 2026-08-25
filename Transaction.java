package absDemo;

public class Transaction {

	public static void main(String[] args) {
		UPIPayment pp = new UPIPayment();
		pp.pay();
		CardPayment cc = new CardPayment();
		cc.pay();
		WalletPayment ww = new WalletPayment();
		ww.pay();

	}

}
