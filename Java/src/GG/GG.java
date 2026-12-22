package GG;
import java.util.stream.Stream;
public class GG {
		public static void main(String[] args) {
			Stream.generate(()->"java")
			.limit(5)
			.forEach(System.out::println);
		}

	}

