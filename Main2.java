package isarelationship;

public class Main2 {
	public static void main(String[] args) {
		Sub1 s = new Sub1(); 
	}

}
class Super1{
	Super1(){
		System.out.println("From Parent");
	}
}
class Sub1 extends Super1{
	Sub1(){
		System.out.println("From child");
	}
}

