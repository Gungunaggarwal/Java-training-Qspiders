package dynamicread;

import java.util.Scanner;

public class program14 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		String a = sc.nextLine();
		int b = a.length();
		if(b<6) {
			System.out.println("Weak");
		}
		else if (b>=6 && b<9) {
			System.out.println("Medium");
		}
		else {
			System.out.println("Strong");
		}
		

	}

}
