package dynamicread;
import java.util.Scanner;

public class program9 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		int b = sc.nextInt();
		if(a>= 85 && b<=30000) {
			System.out.println("Schorlship applied");
		}
		else {
			System.out.println("not applied");
		}

	}

}
