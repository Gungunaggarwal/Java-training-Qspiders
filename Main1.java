package isarelationship;

public class Main1 {
	public static void main(String[] args) {
		
		Derived.test();
		
		System.out.println("*****");
		Base.demo();
		
	}

}

class Base{
	static {
		System.out.println("parent"); 
	}
	static void demo() {
		System.out.println("from parent");
	}
}
class Derived extends Base{
	static {
		System.out.println("child");
	}
	static void test() {
		System.out.println("from child");
	}
	
}