package methodstatements;

import java.util.Scanner;

public class task15 {

	public static void showResult(int a) {
		
		System.out.println(a*a);
	}
		
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		
		showResult(a);
	}

}