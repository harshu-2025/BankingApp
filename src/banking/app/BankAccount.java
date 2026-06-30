package banking.app;

import banking.exceptions.DailyLimitExceededException;
import banking.exceptions.InvalidAmountException;
import banking.exceptions.InvalidBalanceException;

public class BankAccount {

	private int accountNumber;
	private String accountHolder;
	private double balance;

	static final double DAILY_LIMIT = 50000;

	public BankAccount(int accountNumber, String accountHolder, double balance) {
		this.accountNumber = accountNumber;
		this.accountHolder = accountHolder;
		this.balance = balance;
	}

	public int getAccountNumber() {
		return accountNumber;
	}

	public void deposit(double amount) throws InvalidAmountException {

		if (amount <= 0) {
			throw new InvalidAmountException("Invalid Deposit Amount");
		}

		balance += amount;
		System.out.println("Amount Deposited Successfully");
	}

	public void withdraw(double amount)
			throws InvalidAmountException, InvalidBalanceException, DailyLimitExceededException {

		if (amount <= 0) {
			throw new InvalidAmountException("Invalid Withdrawal Amount");
		}

		if (amount > DAILY_LIMIT) {
			throw new DailyLimitExceededException("Daily Limit Exceeded");
		}

		if (amount > balance) {
			throw new InvalidBalanceException("Insufficient Balance");
		}

		balance -= amount;
		System.out.println("Amount Withdrawn Successfully");
	}

	public void display() {
		System.out.println("Account Number : " + accountNumber);
		System.out.println("Account Holder : " + accountHolder);
		System.out.println("Balance : " + balance);
	}
}