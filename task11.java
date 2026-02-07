package arraystatements;

import java.util.Scanner;

public class task11 {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int[] a = {10,-2,30,40};
		
		
		//int largest = a[0];
		for(int i =0;i<a.length;i++) {
			if(a[i]<0) {
				a[i]=0;
		}
		
		System.out.println(a[i]);
		
		

	}}

}
