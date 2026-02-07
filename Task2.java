package exceptionsTask;

import java.util.Scanner;

public class Task2 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		int b = sc.nextInt();
		
		try {
			while(b<=0) {
				System.out.println("enter a positive value");
				b = sc.nextInt();
			}
			System.out.println(a/b);
			
		}
		catch(Exception e) {
			System.out.println(" exception");
		}
	}

}
