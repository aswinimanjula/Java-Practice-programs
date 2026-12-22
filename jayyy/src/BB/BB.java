package BB;
import java.util.function.Consumer;

public class BB {
		public static void main(String[] args) {
			Consumer<String> s= name -> System.out.println("Student" + name); 
			
			s.accept("chandan");
	}
}
