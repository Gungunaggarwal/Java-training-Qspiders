package methodstatements;

import java.util.Scanner;

public class task9 {

	public static int calculateTotal(int a, int b, int c) {
		// TODO Auto-generated method stub
		return a+b+c;
		

	}
	public static void showResult(int total) {
		if(total>=200 ) {
			System.out.println("A");
		}
		else if(total>=100 && total<200){
			System.out.println("B");
		}
		else {
			System.out.println("C");
		}
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		int b = sc .nextInt();
		int c = sc.nextInt();
		int total = a+b+c;
		showResult(total);
	}

}
