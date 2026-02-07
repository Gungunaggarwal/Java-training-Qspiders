package ArrayListExample;
import java.util.ArrayList;
public class example2 {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList a1 = new ArrayList();
		a1.add(10);
		a1.add(20.5);
		a1.add("hai");
		a1.add('k');
		a1.add(0,new Student(101,"dinga"));
		System.out.println(a1);
	}

}
