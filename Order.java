package exceptionsTask;

class OutOfStockException extends Exception{
	OutOfStockException(String msg){
		super(msg);
		
	}
}
class CouponAlreadyUsedException extends Exception{
	CouponAlreadyUsedException(String msg){
		super(msg);
		
	}
}
class RefundPeriodExpiredException extends Exception{
	RefundPeriodExpiredException(String msg){
		super(msg);
		
	}
}
class Rules{
	public static void checkRule(int order, boolean coupon, int days) throws OutOfStockException, CouponAlreadyUsedException, RefundPeriodExpiredException{
		if(order>700) {
			throw new OutOfStockException("Out of stock");
		}
		else if(coupon&&true) {
			throw new CouponAlreadyUsedException("Coupon already used");
		}
		else if(days>7) {
			throw new RefundPeriodExpiredException("Refund time gone");
		}
		else {
			System.out.println("Order placed");
		}
	}
}

public class Order {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Rules r = new Rules();
		try {
			r.checkRule(5,false,9);
		}
		catch(Exception e ) {
			System.out.println(e.getMessage());
		}
		
		

	}

}
