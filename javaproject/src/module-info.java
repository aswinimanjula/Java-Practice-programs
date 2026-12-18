package employee;
public class Employee {
	String name;
	Employee (String name) {
		this.name=name;
	}
	void display() {
		System.out.print(name);
	}
	public static void main(String[] args) {
		Employee e=new Employee("aswini");
		e.display();
		Employee el=new Employee("pavani");
		el.display();
	}
}
