package banking.app;

public class BankApp {

	private Bank bank;

	public BankApp() {

		bank = new Bank();

		bank.addAccount(new BankAccount(101, "Harshini", 10000));
		bank.addAccount(new BankAccount(102, "Priya", 20000));
		bank.addAccount(new BankAccount(103, "Dharshan", 30000));

	}

	public Bank getBank() {
		return bank;
	}
}