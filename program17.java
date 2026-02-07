package dynamicread;

import java.util.Scanner;

public class program17 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		if(a==5) {
			System.out.println("30% hike");
		}
		else if(a==4) {
			System.out.println("20% hike");
		}
		else if(a==3) {
			System.out.println("10% hike");
		}
		else if(a<3) {
			System.out.println("no hike");
		}
		else {
			System.out.println("ERROR");
		}

	}

}
