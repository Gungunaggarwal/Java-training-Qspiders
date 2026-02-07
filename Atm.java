package exceptionsTask;
class SeatUnavailableException extends Exception{
	 SeatUnavailableException (String msg){
		 super(msg);
	 }
}

public class Atm {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
		check(500,1111,1000);

	}
		catch( SeatUnavailableException  n){
			System.out.println(n.getMessage());
			
		}}

	public static void check(int balance, int pin, int cashAvailable) throws  SeatUnavailableException {
		
		if(balance>1000 && pin!=1111 && cashAvailable<balance) {
			throw new  SeatUnavailableException("withdraw fails");
		}
		else {
			System.out.println("withdraw successful");
		}
	}
 
}
