package dynamicread;
import java.util.Scanner;

public class program5 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		char a = sc.nextLine().charAt(0);
		if(a=='a' || a=='e' || a=='i' || a=='o' || a=='u') {
			System.out.println("Vowel");
		}
		else {
			System.out.println("Not vowel");
		}
	}

}
