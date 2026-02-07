package exceptionsTask;


class InvalidAgeException extends Throwable{
	InvalidAgeException(String msg){
	super(msg);
}}

public class vote {
	

	public static void main(String[] args) {
		try {
			checkage(5);
		}
		catch(InvalidAgeException n) {
			System.out.println(n.getMessage());
		}

	}
	public static void checkage(int age) throws InvalidAgeException{
		if(age<18) {
			System.out.println("Min age should be 18");
		}
		else {
			System.out.println("Elligible to vote");
		}
	}

}
