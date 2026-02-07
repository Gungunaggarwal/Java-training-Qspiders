package dynamicread;

import java.util.Scanner;

public class program19 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		if(a>120)
			System.out.println("License cancelled");
		else if(a>=90 && a<=120)
			System.out.println("Heavy fine");
		else if(a>=60 && a<=89)
			System.out.println("Normal fine");
		else 
			System.out.println("No fine");
		

	}

}
