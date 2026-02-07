package statements;

import java.util.Scanner;

public class task3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int a= sc.nextInt();
		int temp=a;
		int k =0;
		while(a>0) {
			int d=a%10;
			k=k*10+d;
			a=a/10;
			
		}
		if(k==temp)
		System.out.println("palindrome");
		else
			System.out.println("not palindrome");
		

	}

}
