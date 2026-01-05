import java.util.Scanner;
public class ATM {
    static void withdraw(int balance,int amount){
        if (amount <= balance){
            balance = balance - amount;
            System.out.println("Withdrawal successful");
            System.out.println("Remaining balance:" +balance);
        }else{
            System.out.println("Insufficient balance");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
    try {
        System.out.print("Enter balance:");
        int balance = sc.nextInt();

        System.out.println("Enter withdrawel amount:");
        int amount = sc.nextInt();
        withdraw(balance,amount);
        
    } 
    catch (Exception e) {
        System.out.println("Invalid input");
    }  
   finally {
    System.out.println("Transaction completed");
    sc.close();
    }
   }
}
