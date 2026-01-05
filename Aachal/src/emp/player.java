package emp;

public class player {

    public static void main(String[] args) {
        Child c = new Child();
    }
}

class Parent1 {
    int a = 10;

    public Parent1() {
        System.out.println("This is parent1 constructor");
    }
}

class Parent2 extends Parent1 {
    public Parent2 () {
        System.out.println("This is Parent2 constructor");
    }
}
