package dynamicread;
import java.util.Scanner;

public class program3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		if(a>0) {
			System.out.println("Positive");
		}
		else if(a==0){
			System.out.println("zero");
			
		}
		else {
			System.out.println("Negative");
		}

	}

}

