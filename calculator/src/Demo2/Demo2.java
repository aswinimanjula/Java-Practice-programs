package Demo2;

abstract class Demo2 {
		abstract void sound();
		void eat() {
			System.out.println("animal is eating");
		}
	}
	class Dog extends Demo2{
		@Override
		void sound() {
			System.out.println("Dog barks");
		}
	}
	class Cat extends Demo2{
		@Override
		void sound() {
			System.out.print("cat meows");
		}
	}
	abstract class Demo1{
		public static void main(String[] args) {
			Dog a=new Dog();
			a.sound
			
			();
			Cat c=new Cat();
			c.sound();
		}
	}


