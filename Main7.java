package inheritance;
import java.util.Scanner;
public class Main7 {
	public static void main(String[] args) {
		System.out.println("Select any of the type");
		System.out.println("1. Mini");
		System.out.println("2. Sedan");
		System.out.println("3. Luxury");
		Scanner sc = new Scanner(System.in);
		int s = sc.nextInt();
		Uber u=null;
		
		if(s==1) {
			Mini m = new Mini(120);
			u=m;
			
			
		}
		else if(s==2) {
			Sedan h = new Sedan(220);
			u=h;
			
		}
		else if (s==3){
			Luxury l = new Luxury(500);
			u=l;
			
		}
		else {
			System.out.println("Output incorrect");
			
		}
		if(u!=null) {
			System.out.println(u.display());
		}
	}

}
class Uber{
	int display() {
		return 0;
	}
	
	
	
}
class Mini extends Uber{
	int price;
	Mini(int price){
		this.price = price;
	}
	int display() {
		return this.price;
	}
	
}
class Sedan extends Uber{
	int price;
	Sedan(int price){
		this.price = price;
	}
	int display() {
		return this.price; 
	}
	
}
class Luxury extends Uber{
	int price;
	Luxury(int price){
		this.price= price;
	}
	int display() {
		return this.price;
	}
	
}
