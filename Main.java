package isarelationship;



public class Main {
	public static void main(String[] args) {
		//wrt to parent classname
		Super.demo();
//		Super.demo1();
//		Super.test1();
//		Super.test();
		System.out.println("******");
		//wrt to child classname
		Sub.demo();
		Sub.demo1();
		
//		Sub.test1();
//		Sub.test();
		System.out.println("****");
		Super s1 = new Super();
		 Sub s = new Sub();
		 s.demo();
		 s.demo1();
		 s.test();
		s.test1();
		System.out.println("******");
		s1.demo();
//		 s1.demo1();
		 s1.test();
//		s1.test1();
		
	}

}
