package emp;

public class inheritance1 {
		public static void main(String[] args) {
			Child c=new Child();
			System.out.println(c.a);
		//	System.out.println(b);
			// TODO Auto-generated method stub
	c.disp();
		}
	}


	class Parent{
		//Super()
		 int a=10;
		int b=20;
		 void disp() {
			System.out.println(a);
			System.out.println(a);
		}
	}
	 class Child extends Parent{
		
	}


