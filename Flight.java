package exceptionsTask;
class  SeatUnavailableException extends Exception{
	 SeatUnavailableException (String msg){
		 super(msg);
	 }
}
public class Flight {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		try {
			checkSeats(30);
			
		}
		catch ( SeatUnavailableException n) {
			System.out.println(n.getMessage());
		}

	}
	public static void checkSeats(int seats) throws  SeatUnavailableException {
		int available = 50;
		if(seats>available) {
			System.out.println("Seats unavailable");
		}
		else {
			System.out.println("available");
		}
		available-= seats;
	}

}
