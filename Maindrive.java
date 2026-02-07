package hasarelation;

public class Maindrive {
	public static void main(String[] args) { 
		Car c = new Car();
		System.out.println(c.setEngine().getHp());
		System.out.println(c.setEngine().setHp(500).getHp());
	}

}
