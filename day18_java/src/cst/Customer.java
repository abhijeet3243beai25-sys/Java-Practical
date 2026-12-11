package cst;

public class Customer {
	
	private int amount=10000;
	
	synchronized void WithDrow(int amount) {
		if(this.amount<amount) {
			System.out.println("Insufficient balance");
			try{wait();}catch(Exception e) {}
		}
		this.amount-=amount;
		System.out.println("Withdraw completed...");
	}
	
	
	synchronized void deposit(int amount) {
		
		this.amount+=amount;
		System.out.println("deposit completed...");
	}
	
	

}
