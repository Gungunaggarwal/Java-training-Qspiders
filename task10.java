package methodstatements;

import java.util.Scanner;

public class task10 {

	public static void showResult(int a) {
		if(a%2==0) {
			System.out.println("Even");
		}
		else {
			System.out.println("odd");
		}
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		
		showResult(a);
	}

}