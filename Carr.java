package hasarelation;

public class Carr {
	private int price;
	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		this.price = price;
	}
	
	public class tyre{
		private String brand;
		public String getBrand() {
			return brand;
		}
		public void setBrand(String brand) {
			this.brand = brand;
		}
		tyre(String brand){
			this.brand = brand;
		}
	}
	
private tyre[] tyree = {new tyre("MRP"), new tyre("APOLLO")};
public tyre[] getTyre() {
	return tyree;
}
public class TyreDriver{
	public static void main(String[] args) {
		Carr c = new Carr();
		System.out.println(c.getTyre()[0].getBrand());
	}
}
}
