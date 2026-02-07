package hasarelation2;

class Carr {
	String brand;

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}
	Engine e = new Engine();
	void display() {
		System.out.println("Brand: " + brand);
		System.out.println("Power: " + e.power);
	}

}
class Engine{
	int power = 120;
	
}
public class Car{
	public static void main(String[] args) {
		Carr c = new Carr();
		c.setBrand("BMW");
		c.display();
	}
}
