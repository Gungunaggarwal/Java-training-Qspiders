package exceptionsTask;
class TemperatureOutOfRangeException extends Exception{
	TemperatureOutOfRangeException(String msg){
		super(msg);
	}
}

public class Temparsture {
	public static void main(String[] args) {
		 try {
			 checkT(-80);
		 }
		 catch(TemperatureOutOfRangeException n) {
			 System.out.println(n.getMessage());
		 }
	}
	public static void checkT(int temp) throws TemperatureOutOfRangeException{
		if(temp>-50 && temp<100) {
			System.out.println("temparature out of range");
		}
		else {
			throw new TemperatureOutOfRangeException("min age is 18");
		}
	}
	

}
