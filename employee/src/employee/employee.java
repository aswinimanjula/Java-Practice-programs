package employee;

public class employee {
	String name;
	employee(String name) {
		this.name=name;
	}
	void display() {
		System.out.println(name);
	}
	public static void main(String[] args) {
		employee e=new employee("aswini");
		e.display();
		employee el=new employee("pavani");
		el.display();
	}
	

}
