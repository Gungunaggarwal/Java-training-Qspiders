package arraystatements;

import java.util.Scanner;

public class task10 {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int[] a = {1,20,39,50};
		int odd=0;
		int even = 0;
		
		
		//int largest = a[0];
		for(int i =0;i<a.length;i++) {
			if(a[i]%2==0) {
				even= even+a[i];
			}
			else {
				odd=odd+a[i];
			}
			
		}
		System.out.println(odd);
		System.out.println(even);
		
		
		
		

	}

}
