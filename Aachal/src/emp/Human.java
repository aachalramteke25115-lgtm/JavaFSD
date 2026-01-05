package emp;

public class Human {
	public static void main(String [] args) {
		
		Human h = new Human();
		Student s1=new Student();
		 Brain b=new Brain(300,20);
		 Heart h=new Heart("Heartbeat",50);
		 Bike b=new Bike("Activa ",90000,"Gray");
		 Book b=new Book("I TOO HAD A LOVE STORY",500,"Orange");
		h.hasA(brain);
		h.hasA(heart);
		s1.hasA(bike);
		s1.hasA(book);	
	}
}

		void hasA(Brain b) {
			System.out.println(b.getsize());
			System.out.println(b.getweight());
		}
        void hasA(Heart h) {
	        System.out.println(h.getjob());
	        System.out.println(h.getweight());
        }
	    	void hasA(Bike b) {
	    		System.out.println(b.getbrand());
	    		System.out.println(b.getprice());
	    		System.out.println(b.getcolor());
	    	}
	    	void hasA(Book b) {
	    		System.out.println(h.getname());
	    		System.out.println(h.getprice());
	    		System.out.println(h.getcolor());
	    	
        }
}
class Heart{
	String job;
	int weight;
	public Heart(String job, int weight) {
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
class Student {
	void hasA(Bike b) {
		System.out.println(b.getbrand());
		System.out.println(b.getprice());
		System.out.println(b.getcolor());
	}
	void hasA(Book b) {
		System.out.println(h.getname());
		System.out.println(h.getprice());
		System.out.println(h.getcolor());
	}
	public static void main(String [] args) {
		
		Student s1= new Student();
		 Bike b=new Bike("Activa ",90000,"Gray");
		 Book b=new Book("I TOO HAD A LOVE STORY",500,"Orange");
		s1.hasA(bike);
		s1.hasA(book);
		
	}

}
class Bike{
	String brand;
	int price;
	String color;
	public Bike (String brand ,int price, String color) {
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
class Book{
	String name;
	int price;
	String color;
	public Book(String name, int price,String color) {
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



