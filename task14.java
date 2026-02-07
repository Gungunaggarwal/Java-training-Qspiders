package methodstatements;

import java.util.Scanner;

public class task14 {

	public static void showResult(int a) {
		for(int i = 1;i<=10;i++) {
			System.out.println(a*i);
		}
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		
		showResult(a);
	}

}
