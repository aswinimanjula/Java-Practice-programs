package prana;

class Parent{
	int number = 100;
	void display() {
		System.out.println("parent method");
	}
}
class child extends Parent {
	int number = 200;
	void show() {
		System.out.println(super.number);
		System.out.println(number);
		super.display();
	}
}

public class Prana {
	public static void main(String[] args) {
		child c = new child();
		c.show();
	}
}
