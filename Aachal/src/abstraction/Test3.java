package abstraction;

import java.util.Scanner;

public class Test3 {
	void gama() {
		System.out.println("connection 3 Establishment");
        Scanner sc=new Scanner(System.in);  
		System.out.println(" please Enter vol1");
		int a = sc.nextInt ();
		System.out.println(" please Enter vol2");
		int b = sc.nextInt ();
		try{
			int c= a/b;
			System.out.println(c);
		}
		catch(Exception e) {
			System.out.println("exception handle by gama");	
		}
       
		System.out.println("Connection 3 Terminate");
	}

}
