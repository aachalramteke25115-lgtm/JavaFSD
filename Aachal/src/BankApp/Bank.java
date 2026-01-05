package BankApp;
public class Bank {
void banking () {
	System.out.println("Bank Connection established");
	ATM card=new ATM();
	try {
		card.transaction();
	}catch (Exception e) {
		System.out.println("");
	}
	card.transaction();
	System.out.println("Bank Connection terminated");
	}
}  
