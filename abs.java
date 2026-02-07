package abstraction;

abstract class abss {
	abstract int add(int a, int b);
	abstract int sub(int a, int b);
	abstract int mul(int a, int b);
	

}
abstract class Abstcal1 extends abss{
	abstract int power(double d, double d1);
	
}
abstract class Abstcal2 extends abss{
	abstract int square(double d);
	
}
public class abs{
	public static void main(String[] args) {
		abs1 a = new abs1();
		System.out.println(a.add(7, 8));
		System.out.println(a.sub(4, 1));
		System.out.println(a.mul(3, 5));
		System.out.println(a.power(2,3));
		abs2 s = new abs2();
		System.out.println(s.add(3, 5));
		System.out.println(s.sub(4, 1));
		System.out.println(s.mul(8, 9));
		System.out.println(s.square(4));
	}
	
}
class abs1 extends Abstcal1{
	int add(int a, int b) {
		return a+b;
	}
	int sub(int a, int b) {
		return a-b;
		
	}
	int mul(int a, int b) {
		return a*b;
	}
	int power(double d, double d1) {
		return (int)(Math.pow(d, d1));
	}
}

class abs2 extends Abstcal2{
	int add(int a, int b) {
		return a+b;
	}
	int sub(int a, int b) {
		return a-b;
		
	}
	int mul(int a, int b) {
		return a*b;
	}
	int square(double d) {
		return(int)(d*d);
	}
	
}
