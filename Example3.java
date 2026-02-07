package ArrayListExample;
import java.util.*;
public class Example3 {
public static void main(String[] args) {
	ArrayList<Integer> a1 = new ArrayList<>();
	a1.add(10);
	a1.add(20);
	a1.add(50);
	a1.addFirst(11);
	a1.addLast(90);
	System.out.println(a1);
	for (Integer i:a1) {
		System.out.println(i);
	}
	ArrayList<String> a2 = new ArrayList<>();
	a2.add("Blue");
	a2.add("Green");
	a2.add("Yellow");
	a2.add("Pink");
	for(String i :a2) {
		System.out.println(i);
	}
	
}
}
