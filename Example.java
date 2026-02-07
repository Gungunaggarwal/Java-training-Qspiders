package ArrayListExample;

import java.util.ArrayList;

public class Example {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList a1 = new ArrayList();
		a1.add(10);
		a1.add(20.5);
		a1.add("hai");
		a1.add('k');
		a1.add(true);
		System.out.println(a1);
		ArrayList a2 = new ArrayList();
		a2.add(15);
		a2.add(a1);
		System.out.println(a2);
		ArrayList a3 = new ArrayList();
		a3.add(10);
		a3.add("hai");
		a3.add(0,"start");
		System.out.println(a3);
		ArrayList a4 = new ArrayList();
		a4.add(55);
		a4.addAll(1,a3);
		System.out.println(a4);
		

	}

}
