package statements;

import java.util.Scanner;
public class task4 {

	

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);
	        int n = sc.nextInt();

	        int sum = 0;
	        int product = 1;

	        for (int i = 1; i <= n; i++) {
	            if (n % i == 0) {
	                sum = sum + i;
	                product = product * i;
	            }
	        }

	        System.out.println("Sum of factors = " + (sum-n));
	        System.out.println("Product of factors = " + product);
	        if((sum-n)==n) {
	        	System.out.println("perfect number");
	        }
	    }	    }
	
