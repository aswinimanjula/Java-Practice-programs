package Ram;

public class Ram {
	public static void main(String[] args) {
		try {
			int a=10/10;
			System.out.println(a);
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
		}
		finally {
			System.out.println("code complete");
		}
	}

}
