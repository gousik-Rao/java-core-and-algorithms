package pack.FullStack.DB;

import java.util.Scanner;

public class ATM {
	
	public static void main(String[] arg) {
		Scanner sc = new Scanner(System.in);

		final int pin = 5758;
		
		System.out.println("\t\tWelcome to HELLO ATM\n\n");
		double withAmount = 0, deposit = 0, balance = 0;

		while(true) {
		System.out.print("Enter your pin : ");
		int userPin = sc.nextInt();
		
		if(userPin == pin) {
			System.out.println("1.Cash Withdrawal");
			System.out.println("2.Cash Deposit");
			System.out.println("3.Balance Enquiry");
			System.out.println("4.Exit");
			System.out.print("\nEnter an option to proceed : ");
			int option = sc.nextInt();
			
			if(option == 1) {
				System.out.print("\nEnter amount to withdraw :");
				withAmount = sc.nextInt();
				if(withAmount > balance) {
					System.out.println("Insufficient Balance\n");
				}else {
					balance -= withAmount;
					System.out.println("Withdrawal Successfull");
//					System.out.println("Your Balance : " + balance);
				}
				System.out.println("");
				
			}else if(option == 2) {
				System.out.print("Enter amount : ");
				deposit = sc.nextInt();
				
				if(deposit <= 0) {
					System.out.println("Enter valid amount !!\n");
				}else {
					balance += deposit;
					System.out.println("Amount Deposited Successfully\n");
//					System.out.println("Your Balance : Rs." + balance + "\n");
				}
				
			}else if(option == 3) {
				System.out.println("Balance : " + balance + "\n");
				
			}else if(option == 4) {
				System.out.println("Thank you for visiting");
				break;
			}else {
				System.out.println("Incorrect Option !!\n");
			}
		}else {
			System.out.println("Incorrect Pin\n");
		}
		}
		sc.close();
	}

	
	
}
