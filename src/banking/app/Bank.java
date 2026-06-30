package banking.app;

import banking.exceptions.InvalidAccountException;

public class Bank {

	private BankAccount[] accounts = new BankAccount[10];
	private int count = 0;

	public void addAccount(BankAccount account) {
		accounts[count++] = account;
	}

	public BankAccount findAccount(int accountNumber)
			throws InvalidAccountException {

		for (int i = 0; i < count; i++) {

			if (accounts[i].getAccountNumber() == accountNumber) {
				return accounts[i];
			}
		}

		throw new InvalidAccountException("Invalid Account Number");
	}
}