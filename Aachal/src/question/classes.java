package question;


class Student  {
	
}

class Human extends Student   {
	
	
	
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




	