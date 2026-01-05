package emp;

public class Student1 {
	public static void main(String [] args) {
		
		Student s = new Student();
		 Bike b=new Bike("Activa ",90000,"Gray");
		 Heart h=new Heart("Heartbeat",50);
		s.hasA(b);
		s.hasA(h);
		
	}

}
class Student {
	 Bike b=new Bike("Activa ",90000,"Gray");
	void hasA(Bike b) {
		System.out.println(b.getbrand());
		System.out.println(b.getprice());
		System.out.println(b.getcolor());
	}
	void hasA(Heart h) {
		System.out.println(h.getjob());
		System.out.println(h.getweight());
	}
	
}
	
class Bike{
	String brand;
	int price;
	String color;
	public Bike (String brand ,int price, String color) {
		super();
		this.brand=brand;
		this.price=price;
		this.color=color;
	}
	public String getbrand() {
		return brand;
		
	}
		public int getprice() {
		return price;
		
	}
	public String getcolor() {
		return color;
		
	}
}
class Heart{
	String job;
	int weight;
	public Heart(String job, int weight) {
		super();
		this.job=job;
		this.weight=weight;

	}
	public String getjob() {
		return job;
		
	}
	public int getweight() {
		return weight;
		
	}

}
class Book{
	String name;
	int price;
	String color;
	public Book (String name ,int price, String color) {
		super();
		this.name=name;
		this.price=price;
		this.color=color;
	}
	public String getname() {
		return name;
		
	}
		public int getprice() {
		return price;
		
	}
	public String getcolor() {
		return color;
		
	}
}
class Brain {
	int size;
	double weight;
	public Brain(int size, double weight) {
		super();
		this.size=size;
		this.weight=weight;

	}
	public int getsize() {
		return size;
		
	}
	public double getweight() {
		return weight;
		
	}
	
}