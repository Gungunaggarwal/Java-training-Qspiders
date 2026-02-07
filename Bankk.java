package encapsulation;

public class Bankk {
	
		private int amount;
		private int balance;
		//int widraw;
		void setV(int amount, int balance) {
			if(amount>0 && (balance-amount)>=15000) {
				this.balance -=amount;
			}
			else {
				System.out.println("Widraw cant happen");
			}
		}
		int getV() {
			return balance; 
			
		}
		
		
		public static void main(String[] args) {
		Bankk m = new Bankk();
			m.amount =1000;
			m.balance = 15000;
			m.setV(1000,15000);
			
			System.out.println(m.getV());
			
		}

	
}
