package dynamicread;
import java.util.Scanner;
public class program21 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		        Scanner sc = new Scanner(System.in);

		        System.out.println("\nChoose operation:");
		        System.out.println("1. Poha");
		        System.out.println("2. Pasta");
		        System.out.println("3. Dosa");
		        System.out.println("4. Idli");

		        System.out.print("Enter your choice: ");
		        int choice = sc.nextInt();

		        if (choice == 1) {
		            System.out.println("100");
		        } 
		        else if (choice == 2) {
		            System.out.println("200");
		        } 
		        else if (choice == 3) {
		            System.out.println("120");
		        } 
		        else if (choice == 4) {
		        	System.out.println("180");
		        } 
		        else {
		            System.out.println("Invalid choice");
		        }

		    
		    }
		


	}


