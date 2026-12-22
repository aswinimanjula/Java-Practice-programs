package predicate;

	import java.util.function.Predicate;
	public class predicate{
	public static void main(String[] args) {
		Predicate<Integer> checkEven = n -> n % 2 == 0;
		System.out.println(checkEven.test(0));
		System.out.println(checkEven.test(31));
	}
	}
	
	


