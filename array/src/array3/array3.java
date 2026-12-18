package array3;

	import java.util.*;
	public class array3{
		public static void main(String[] args) {	
			Map<Integer,String> s=new HashMap<>();
			s.put(101,"chandan");
			s.put(102,"rahul");
			s.put(103, "priya");
			System.out.println(s.get(101));
			System.out.println(s.containsKey(102));
			System.out.println(s.containsValue("priya"));
			
			
		    System.out.println(s.size());
		    s.remove("chandan");
		    System.out.println(s);
		}

}
