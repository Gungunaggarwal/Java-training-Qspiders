package methodstatements;

import java.util.Scanner;

public class task13 {

	public static void showResult(int a) {
		if(a>21) {
			System.out.println("Elligible to vote");
		}
		else {
			System.out.println("Not elligible to vote");
		}
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		
		showResult(a);
	}

}
