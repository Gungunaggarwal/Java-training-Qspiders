package isarelationship;

public class Main4 {
	public static void main(String[] args) {
//		static String name = "Din";
//		int price = 130;
		Studentt s = new Studentt();
		System.out.println(s.name);
		s.display();
	}

}
class Personn{
	static String name = "Dingaa";
	int price = 100;
	
}
class Studentt extends Personn{
	static String name = "Dingaaaa ";
	
	void display() {
		System.out.println(name);
		System.out.println(super.name);
		System.out.println(price);
		System.out.println(super.price);
	}
	
}
