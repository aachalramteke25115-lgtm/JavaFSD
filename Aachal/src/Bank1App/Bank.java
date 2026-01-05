package Bank1App;

import java.util.Scanner;

class BankApp {
    int acc;
    String pass;

    BankApp(int acc, String pass) {
        this.acc = acc;
        this.pass = pass;
    }

    void verify(int u_acc, String u_pass) {
        if (u_acc == acc && u_pass.equals(pass)) {
            System.out.println("Login Success");
        } else {
            System.out.println("Unsuccessful");
        }
    }
}

public class Bank {
    public static void main(String[] args) {
        BankApp b = new BankApp(1234, "Aachal");
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter account number: ");
        int u_acc = sc.nextInt();
        sc.nextLine(); // consume newline

        System.out.print("Enter password: ");
        String u_pass = sc.nextLine();

        b.verify(u_acc, u_pass);
    }
}