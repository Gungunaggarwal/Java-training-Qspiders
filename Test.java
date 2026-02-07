package abstraction;

abstract class Test {
	static int x=7;
	
	abstract void add(int a, int b);
	

}
 class Demo extends Test{
	void add(int a, int b) {
		System.out.println(a+b);
	}

public static void main(String[] args) {
	System.out.println(Test.x);
	Demo t = new Demo();
	t.add(4, 6);
}
}