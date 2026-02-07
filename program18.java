package dynamicread;

import java.util.Scanner;

public class program18 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String a = sc.nextLine();
		int b = sc.nextInt();
		if(a.equals("Admin") || a.equals("Manager") || a.equals("User")) {
			if(b==11) {
				System.out.println("Matching");
			}
			else {
				System.out.println("Wrong password");
			}
		}
		else {
			System.out.println("No");
		}

	}

}
