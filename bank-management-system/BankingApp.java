//Banking Application
import java.util.Scanner;

class Bank {
	//Amount in bank
	private double savings = 0;

	//Deposit method
	public void deposit(double amount){
		savings += amount;
		System.out.println("Amount: " + amount + " Successfully deposited ");
	}

	//Withdraw method
	public void withdraw(double withdrawAmount) {
		savings -= withdrawAmount;
		System.out.println("Amount Withdrawed: " + withdrawAmount + "\nCurrent Balance: " + savings);
	}

	//Balance Enquiry method
	public void balanceEnquiry(){
		System.out.println("Current Balance: "+savings);
	}
}

public class BankingApp{
	public static void main(String[] args){
		Boolean exit = false;
		int option;

		//Creating Scanner object
		Scanner sc = new Scanner(System.in);

		//Creating saving account object
		Bank rajuSavingAccount = new Bank();

		//Menu 
		do {
			System.out.print("\nWelcome To Banking System\n\n****MENU***\n1.Deposit\n2.Withdraw\n3.Balance Enquiery\n4.Exit\nEnter your option: ");
			option = sc.nextInt();

			System.out.println("\nResult:");

			switch(option) {
				//Deposit amount
				case 1:
					System.out.print("Enter deposit amount: ");
					rajuSavingAccount.deposit(sc.nextDouble());
					break;
				
				//Withdraw amount
				case 2:
					System.out.print("Enter withdraw amount: ");
					rajuSavingAccount.withdraw(sc.nextDouble());
					break;

				//Balance Enquiry
				case 3:
					rajuSavingAccount.balanceEnquiry();
					break;

				//Exit from app
				case 4:
					exit = true;
					System.out.println("Exited successfully!");
					break;
				
				default:
					System.out.println("Invalid option!, Try again");
					break;
			}
		} while(!exit);
	}
}