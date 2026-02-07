package abstraction;

abstract class Demo1 {


	static int x=7;
	
	abstract void add(int a, int b);
	

}
 public class Dem extends Demo1{
	void add(int a, int b) {
		System.out.println(a+b);
	}

public static void main(String[] args) {
	System.out.println(Test.x);
	Dem t = new Dem();
	t.add(4, 6);
}
}
