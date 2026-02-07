package isarelationship;

public class Main3 {
	public static void main(String[] args) {
		Student s = new Student("Dingi", 10);
		System.out.println(s.name);
		System.out.println(s.sid); 
	}

}
class Person{
	String name;
	Person(String name){
		this.name = name;
	}
	
}
class Student extends Person{
	int sid;
	Student(String name, int sid){
		super(name);
		this.sid = sid;
		
	}
	
	
}
