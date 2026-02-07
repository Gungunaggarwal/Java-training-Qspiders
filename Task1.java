package methodchaining;


public class Task1 {
	String name;
	double price;
	double discount;
	int quantity;
	public Task1 setName(String name) {
		this.name = name;
		return this;
	}
	
	public Task1 setPrice(double price) {
		this.price = price;
		return this;
	}
	
	public Task1 setDiscount(double discount) {
		this.discount = discount;
		return this;
	}
	
	public Task1 setQuantity(int quantity) {
		this.quantity = quantity;
		return this;
	}
	void display() {
		System.out.println(name);
		System.out.println(price);
		System.out.println(discount);
		System.out.println(quantity);
		
	}
	public static void main(String[] args) {
		Task1 t = new Task1();
		t.setName("Gungun").setDiscount(90).setPrice(900).setQuantity(1).display();
		
	}
	

}
