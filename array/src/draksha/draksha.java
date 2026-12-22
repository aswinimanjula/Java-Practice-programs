package draksha;

	interface Data<T>{
		void display(T value);
	}
	class MyData<T> implements Data<T>{
		public void dispaly(T value) {
			System.out.println(value);
		}
	}
	public class draksha{
		public static void main(String[] args) {
			MyData<Integer> ob = new MyData<>();
			ob.dispaly(100);
			MyData<String> ob2 = new MyData<>();
			ob2.display("Chandan");
		}
	}


