package dynamicread;
import java.util.Scanner;
public class program10 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		if(a==74) {
			System.out.println("Fine");
		}
		else if(a>60 && a<74) {
			System.out.println("light fine");
		}
		else if(a<60) {
			System.out.println("Heavy fine");
		}
		else {
			System.out.println("no fine");
		}

	}

}
