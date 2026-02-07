package arraystatements;

import java.util.Scanner;

public class task12 {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int[] a = {10,20,30,40};
		int sum =0;
		for(int i =0;i<a.length;i++) {
			sum=sum+a[i];
			
		}
		
		System.out.println(sum/a.length);
		
		

	}
}


