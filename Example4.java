package ArrayListExample;

import java.util.ArrayList;

public class Example4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Object> a3 = new ArrayList<>();
		a3.add(10);
		a3.add("True");
		a3.add(true);
		a3.addFirst(11);
		a3.addLast(90.9);
		System.out.println(a3);
		for (Object i:a3) {
			System.out.println(i);
		}

	}

}
