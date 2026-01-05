package emp;

public class SecurityApp {
	public static void main (String []args) {
		Army a = new Army ();
		Navy b = new Navy();
		AirForce c = new AirForce(); 
		System.out.println();
		a.job();
		a.protect();
		a.useTank();
		System.out.println();
		b.job();
		b.protect();
		b.useShips();
		System.out.println();
		c.job();
		c.protect();
		c.useJets();
	}
}


