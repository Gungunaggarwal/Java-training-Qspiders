package arraystatements;

import java.util.Scanner;

public class task18 {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int[] a = {10,20,30,40};
		int b = sc.nextInt();
		for(int i =0;i<a.length;i++) {
			if(b==a[i]) {
				System.out.println(i);
				return;
			
		}}
			
				System.out.println("not exist");
			
		
		
		
		

	}
}


