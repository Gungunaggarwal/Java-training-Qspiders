package hasarelation2;
class bankaccc {
	customer c = new customer("ayush", "9898989898");

	public customer getC() {
		return c;
	}}
public class Bankacc{
	public static void main(String[] args) {
		bankaccc b = new bankaccc();
		
		System.out.println(b.getC().name + " " + b.getC().number);
	}
}

class customer {
	String name, number;
	
	customer(String name, String number) {
		this.name = name;
		this.number = number;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getNumber() {
		return number;
	}

	public void setNumber(String number) {
		this.number = number;
	}
	
}

