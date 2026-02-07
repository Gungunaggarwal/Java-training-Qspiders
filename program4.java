package dynamicread;
import java.util.Scanner;
public class program4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		if(a%5==0 && a%3==0) {
			System.out.println("Yes");
			
		}
		else {
			System.out.println("no");
		}

	}

}
