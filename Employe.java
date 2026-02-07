package encapsulation;

public class Employe {
	private int salary;
	public void setS(int salary) {
		if(salary>0) {
			this.salary = salary;
		}
	}
	public int getS() {
		return salary;
	}
	public static void main(String[] args) {
		Employe m = new Employe();
		m.salary =100000;
		m.setS(100000);
		
		System.out.println(m.getS());
	}

}


	


