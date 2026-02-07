package oopfundamentals;

public class Marker {
	Marker(){
		System.out.println("From marker ");
	}
public static void main(String[] args) {
	System.out.println("Main starts");
	Marker m = new Marker();
	System.out.println("Main ends");
	
}

}
