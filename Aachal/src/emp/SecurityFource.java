package emp;

public class SecurityFource {
	public static void main (String []args) {
		Army a = new Army ();
		a.job();
		a.useTank();
		a.protect();
		System.out.println();
		
		Navy b = new Navy();
		b.job();
		b.useShips();
		b.protect();
		System.out.println();
		
		AirForce c = new AirForce(); 
		c.job();
		c.useJets();
		c.protect();
		
	}
}
class SecurityForces{
	void job() {
		System.out.println("This is my job");
	}
	void protect() {
		System.out.println("To protect Nation");
	}
}
class Army extends SecurityForces{
	void useTank() {
		System.out.println("Army use Tank");
	}
	void protect() {
		System.out.println("protect Land");
	}
}
class Navy extends SecurityForces{
	void useShips() {
		System.out.println("Navy use Ships");
	}
	void protect() {
		System.out.println("protect distroyers");
	}
}
class AirForce extends SecurityForces {
	void useJets () {
		System.out.println("AirForce use Jets");
	}
	void protect() {
		System.out.println("protect Air ways");
	}
}