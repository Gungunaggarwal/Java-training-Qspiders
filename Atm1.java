package exceptionsTask;
class SeatUnavailableException1 extends Exception{
	 SeatUnavailableException1 (String msg){
		 super(msg);
	 }
}

public class Atm1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
		check(500,1111,1000);

	}
		catch( SeatUnavailableException1  n){
			System.out.println(n.getMessage());
			
		}}

	public static void check(int balance, int pin, int cashAvailable) throws  SeatUnavailableException1 {
		
		if(balance>1000 && pin!=1111 && cashAvailable<balance) {
			throw new  SeatUnavailableException1("withdraw fails");
		}
		else {
			System.out.println("withdraw successful");
		}
	}

}