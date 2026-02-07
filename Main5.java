package inheritance;

public class Main5 {
	public static void main(String[] args) {
		Employe e = new Employe("Manager",77,"djjs","Xyz");
		Person p =e;//upcasting
		Employe e1 = (Employe)p;//Downcasting
		System.out.println(e1.namee);
		System.out.println(e1.address);
		System.out.println(e1.id);
		System.out.println(e1.role);
		
		
		
	}

}

class Person{
	String address;
	String namee;
	Person(String address, String namee){
		this.namee=namee;
		this.address=address;
	}
	
}
class Employe extends Person{
	String role;
	int id;
	Employe(String role, int id, String address,String namee){
		super(address, namee);
		this.role = role;
		this.id=id;
	}
	
}
