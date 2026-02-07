package ArrayListExample;
import java.util.*;
public class Example5 {
public static void main(String[] args) {
	ArrayList<Integer> a1 = new ArrayList<>();
	a1.add(10);
	a1.add(20);
	a1.add(50);
	
	Iterator i = a1.iterator();
	ListIterator i1= a1.listIterator(3);
//	System.out.println(i.next());
//	System.out.println(i.next());
//	System.out.println(i.next());
	while(i.hasNext()) {
		System.out.println(i.next());
	}
	while(i1.hasPrevious()) {
		System.out.println(i1.previous());
	}
	
}
}
