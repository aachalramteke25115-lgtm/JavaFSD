package abstraction;

public class Test1 {
	void alpha() {
		System.out.println("connection 1 Establishment");
		Test2 t2= new Test2();
		t2.beta();
		System.out.println("connection 1 Terminate");
	}

}
