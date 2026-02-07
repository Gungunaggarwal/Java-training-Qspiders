package oopfundamentals;

public class Test {
	
		static int a = 10;
		static int b;
		static {
			System.out.println("from sib");  
		}

		public static void main(String[] args) {
			// TODO Auto-generated method stub
			System.out.println("From main");
			demo();
			

		}
		public static void demo() {
			System.out.println("From demo");
		}
		static {
			System.out.println(a);
		}

	}



