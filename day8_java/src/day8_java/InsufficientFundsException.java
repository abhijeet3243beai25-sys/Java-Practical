package day8_java;

public class InsufficientFundsException extends Account {
	InsufficientFundsException(String message){
	super(message);
	}
	
	void Withdrow(int amount) {
	if(amount>balance) {
		throw new  InsufficientFundException("Insufficient balance");
	}
	}
}
