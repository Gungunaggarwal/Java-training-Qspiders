package oopfundamentals;

public class Example {
	public static void demoD() {
		System.out.println("from main");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		demoD();
		Example.demoD();
		Example e = new Example();
		e.demoD();
		Example e1= new Example();
		e1.demoD(); 

	}

}
