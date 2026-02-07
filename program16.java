package dynamicread;

import java.util.Scanner;

public class program16 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String b = sc.nextLine();

		int a = sc.nextInt();
		
		if(a>=90 && b=="yes") {
			System.out.println("Tier 1 ");
		}
		else if(a>=90) {
			System.out.println("tier 2");
		}
		else if(a>=75) {
			System.out.println("tier 3");
		}
		else {
			System.out.println("rejected");
		}
		

	}

}
