package statements;

import java.util.Scanner;

public class task5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int count=0;
		for(int i =1;i<=n;i++) {
			if(n%i==0) {
				count++;
			}
			
			
		}
		if(count>2) {
			System.out.println("composite");
		}
		else {
			System.out.println("not composite");
		}

	}

}
