package encapsulation;

public class Bank {
	
	private int balance;
	int deposit;
	public void setB(int balance) {
		
			this.balance = balance;
		
	}
	public int getB() {
		return balance;
	}
	public void setD(int deposit) {
		if(deposit>0) {
		this.balance+=deposit;
	}}
	
	public static void main(String[] args) {
		Bank m = new Bank();
		m.balance =100;
		m.deposit=200;
		m.setB(100);
		m.setD(200);
		
		System.out.println(m.getB());
	}

}
