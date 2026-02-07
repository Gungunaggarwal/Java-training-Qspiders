package arraystatements;

import java.util.Scanner;

public class task5 {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int[] a = {10,20,30,40};
		
		
		int largest = a[0];
		for(int i =1;i<a.length;i++) {
			if(a[i]>largest) {
				largest = a[i];
			}
		}
		
		
		System.out.println(largest);
		

	}}



