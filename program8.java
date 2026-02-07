package dynamicread;
import java.util.Scanner;
public class program8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int w = sc.nextInt();
		int b = sc.nextInt();
		if(b>=w && w%100==0) {
			System.out.println("allowed");
		}
		else {
			System.out.println("cant allow");
		}

	}

}
