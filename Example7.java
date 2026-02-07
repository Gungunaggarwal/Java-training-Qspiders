package ArrayListExample;
import java.util.*;
public class Example7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Student> a = new ArrayList<>();
		a.add(new Student(101,"Dinga"));
		a.add(new Student(102,"jinga"));
		System.out.println(a);
		
		ArrayList a1=new ArrayList();
		a1.add(10);
		a1.add("haai");
		a1.add(23);
		a1.add(10);
		System.out.println(a1.contains(10));
		System.out.println(a1.indexOf(10));
		System.out.println(a1.lastIndexOf(10));
		System.out.println(a1.get(1));
		
		//based on the id check if student present or not
		int searchid=102;
		boolean check=false;
		for(Student s:a) {
		if(s.getid()==searchid) {
			System.out.println("Student is present with name: "+s.getname());
			check=true;
		}
		}
		if(check==false) {
			System.out.println("student not present");
		}
		
	}
	
		
		

	}


