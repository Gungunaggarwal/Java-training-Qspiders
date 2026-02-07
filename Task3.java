package methodchaining;

public class Task3 {


	String brand;
	int warranty;
	double price;
	String color;
	
	
	
	public Task3 setBrand(String brand) {
		this.brand = brand;
		return this;
	}
	
	public Task3 setColor(String color) {
		this.color = color;
		return this;
	}
	
	
	public Task3 setWarranty(int warranty) {
		this.warranty = warranty;
		return this;
	}
	
	public Task3 setPrice(double price) {
		this.price = price;
		return this;
	}
	void display() {
		System.out.println("Brand: " + brand);
		System.out.println("Colour: " + color);
		System.out.println("Price: " + price);
		System.out.println("Warranty: "+ warranty);
		
		
	}
	public static void main(String[] args) {
		Task3 t = new Task3();
		t.setBrand("Apple").setColor("Blue").setPrice(90000).setWarranty(2).display();
		
		
	}
	


}
