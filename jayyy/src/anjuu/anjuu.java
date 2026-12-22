package anjuu;

public class anjuu {
	@FunctionalInterface
	interface Message{
		void show();
	}
	public static void main(String[] args) {
		Message m=new Message() {
			public void show() {
				System.out.println("i am aishuu");
			}
		};
		m.show();
	
	}

}
