package BankApp;
public class ATM {
	void transaction() throws Exception {
		System.out.println("Connection 3 Estabilished");
		Scanner input=new Scanner(System.in);
		System.out.println("Please Enter v1:");
		int a=input.nextint();
		System.out.println("Please Enter v2:");
		int b=input.nextint();
		try {
			int c=a/b;
			System.out.println(c);
		}catch(Exception e) {
			System.out.println("exception handled by atm");
			throw e;
		}
		System.out.println("ATM Connection terminated");
		input.close();
	}

}
