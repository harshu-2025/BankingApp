package banking.app;

import java.util.Scanner;

import banking.exceptions.DailyLimitExceededException;
import banking.exceptions.InvalidAccountException;
import banking.exceptions.InvalidAmountException;
import banking.exceptions.InvalidBalanceException;

public class Test {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		BankApp app = new BankApp();
		Bank bank = app.getBank();

		try {

			System.out.print("Enter Account Number : ");
			int accNo = sc.nextInt();

			BankAccount account = bank.findAccount(accNo);

			System.out.println("\n1. Deposit");
			System.out.println("2. Withdraw");
			System.out.print("Enter Choice : ");
			int choice = sc.nextInt();

			switch (choice) {

			case 1:

				System.out.print("Enter Deposit Amount : ");
				double deposit = sc.nextDouble();

				account.deposit(deposit);
				break;

			case 2:

				System.out.print("Enter Withdrawal Amount : ");
				double withdraw = sc.nextDouble();

				account.withdraw(withdraw);
				break;

			default:
				System.out.println("Invalid Choice");
			}

			account.display();

		}

		catch (InvalidAccountException e) {
			System.err.println(e.getMessage());
		}

		catch (InvalidAmountException e) {
			System.err.println(e.getMessage());
		}

		catch (InvalidBalanceException e) {
			System.err.println(e.getMessage());
		}

		catch (DailyLimitExceededException e) {
			System.err.println(e.getMessage());
		}

		finally {
			System.out.println("\nThank You...");
			sc.close();
		}
	}
}