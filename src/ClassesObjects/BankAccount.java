package pack.ClassesObjects;

public class BankAccount {
	String accountNumber;
	double balance;

	public BankAccount(String accountNumber,double balance) {
		this.accountNumber=accountNumber;
		this.balance=balance;
	}


	public void deposit(double amount) {
		balance=balance+amount;
		System.out.println("Amount deposited successfully");
	}

	public void withdraw(double amount) {
		if(balance < amount) {
			System.out.println("Insufficient Balance");
		}else {
			balance=balance-amount;
		}
	}

	public void printAccountDetails() {
		System.out.println("Account number:"+accountNumber+"\nAccount Balance:"+balance);
	}

	public static void main(String[] arg) {
		BankAccount b1 = new BankAccount("CLAP1234",200);
//		BankAccount b2=new BankAccount("SBN345G",20);

		b1.deposit(300);
		//b1.withdraw(201);
		b1.printAccountDetails();
	}
}
