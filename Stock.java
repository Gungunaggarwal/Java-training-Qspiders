package exceptionsTask;
class OutOfStockException extends Exception{
	OutOfStockException(String msg){
		super(msg);
	}
}

public class Stock {

	public static void main(String[] args) {
		try {
			checkStock(150);
		}
		catch(OutOfStockException n) {
			System.out.println(n.getMessage());
		}
		

	}
	public static void checkStock(int stock) throws OutOfStockException{
		if(stock>100) {
			throw new OutOfStockException("not available");
			//System.out.println("not available");
			
		}
		else {
			System.out.println("available");
			
		}
	}

}
