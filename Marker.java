package encapsulation;

public class Marker {
	private int price;
	private String color;
	public int getPrice() {
		return price;
		
	}
	public void setPrice(int price) {
		this.price = price;
	}
	public String getColor() {
		return color;
	}
	public void setColor(String Colour) {
		this.color = color;
	}
	public static void main(String[] args) {
		Marker m = new Marker();
		m.price = 10;
		m.color = "Red";
		m.setColor("Red");
		m.setPrice(10);
		System.out.println(m.getPrice());
		System.out.println(m.getColor());
		
	}

}
