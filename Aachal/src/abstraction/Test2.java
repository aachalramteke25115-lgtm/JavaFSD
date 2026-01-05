package abstraction;

public class Test2 {
  void beta () {
	System.out.println("Connection 2 Establishment");
	Test3 t3 = new Test3();
	t3.gama();
	System.out.println("Connection 2 Terminate");
}
}
