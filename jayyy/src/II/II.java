package II;
import java.util.stream.*;
import java.util.*;

public class II {
			 public static void main(String[] args) {
				 List<Integer> numbers=Arrays.asList(10,20,30,40,15,26,35);
				 numbers.stream()
				 .filter(n->n%2==0)
		.forEach(System.out::println);
		}
		}