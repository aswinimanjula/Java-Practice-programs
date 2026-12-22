package sweety;

	class Boxdata<T,U>{
		private T value;
		private U name;
		public void setValue(T value,U name) {
			this.value=value;
			this.name=name;
		}
		public T getValue() {
			return value;
		}
		public U getname() {
			return name;
		}
	}
	public class sweety{
		public static void main(String[] args) {
			Boxdata<Integer,String>b1=new Boxdata<>();
			b1.setValue(100,"chandan");
			System.out.println(b1.getValue());
			Boxdata<String,Integer> b2=new Boxdata<>();
			b2.setValue("chandan",4000);
			System.out.println(b2.getValue());
		}
	}

