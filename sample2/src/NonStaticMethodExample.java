class BankAccount{
	String accountHolder;
	double balance;
	BankAccount(String name, double initialBalance){
		accountHolder = name;
		balance = initialBalance;
			
	}
	void depoist(double amount) {
		balance += amount;
		System.out.println(accountHolder + "deposited $" +amount);
		System.out.println("New balance: $" +balance);
	}
	void withdraw(double amount) {
		if(amount <= balance) {
			balance -= amount;
			System.out.println(accountHolder+ "withdrew $" + amount);
			System.out.println("New balance $" +balance);
			}else {
				System.out.println("insufficient fund for" +accountHolder);
			}
	}
}
public class NonStaticMethodExample {
	public static void main(String[] args) {
		BankAccount acc1 = new BankAccount("alice",1000);
		BankAccount acc2 = new BankAccount("Bob",500);
		acc1.depoist(200);
		acc1.withdraw(150);
		acc2.depoist(300);
		acc2.withdraw(1000);
		
	}
	
	
}