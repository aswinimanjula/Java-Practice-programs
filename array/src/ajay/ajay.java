package ajay;

import java.util.LinkedHashMap;
public class ajay {
			public static void main(String[] args) {
				LinkedHashMap<Integer,String> S = new LinkedHashMap<>();
				S.put(1,"anju");
				S.put(2,"sanjana");
				S.put(3,"ananya");
				S.put(4,"ankitha");
				S.put(5,"anuradha");
				System.out.println(S);
				S.remove(4,"ankitha");
				System.out.println(S);
				System.out.println(S.isEmpty());
				S.clear();
				System.out.println(S);
				
				
				
				
			}
	}

