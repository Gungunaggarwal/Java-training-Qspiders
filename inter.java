package abstraction;

public class inter {
	public static void main(String[] args) {
		Wagon w = new Wagon(false,4);
		Hondacity h = new Hondacity(true,8);
		Innova i = new Innova(false,4);
		System.out.println("Wegan ");
		System.out.println("Sedan " +w.isSedan);
		System.out.println("Mileage " + w.getMileage());
		System.out.println("Seats " + w.seats);
		System.out.println("Hondacity ");
		System.out.println("Mialeage " + h.getMileage());
		System.out.println("Sedan " + h.isSedan);
		System.out.println("Seats " + h.seats);
		System.out.println("Innova");
		System.out.println("Mileage" + i.getMileage());
		System.out.println("Sedan " + i.isSedan);
		System.out.println("Seats " + i.seats);
	}

}
abstract class Car{
	boolean isSedan;
	int seats;
	public boolean getisSedan() {
		return isSedan;
	}
	
	public int getSeats() {
		return seats;
	}
	abstract int getMileage(); 
	
}
class Wagon extends Car{
	Wagon(boolean isSedan, int seats){
		this.isSedan=isSedan;
		this.seats=seats;
	}
	int getMileage(){
		return 19;
	}
	
}
class Hondacity extends Car{
	Hondacity(boolean isSedan, int seats){
		this.isSedan=isSedan;
		this.seats=seats;
	}
	int getMileage(){
		return 14;
	}
	
	
}
class Innova extends Car{
	Innova(boolean isSedan, int seats){
		this.isSedan=isSedan;
		this.seats=seats;
	}
	int getMileage(){
		return 39;
	}
}
