package oopfundamentals;

public class Book {
	private int price;
	public void setPrice(int price) {
		if(price>0) {
			this.price = price;
		}
	}
	public int getPrice() {
		return price;
	}
	public static void main(String[] args) {
		Book b = new Book();
		b.price =100;
		b.setPrice(100);
		
		System.out.println(b.getPrice());
	}

}
