package oopfundamentals;

public class Customer {
	int cid;
	String name;
	String add;
	Customer(int cid ){
		this.cid=cid;
		
	}
	Customer(int cid , String name ){
		this(cid);
		this.name=name;
		
	}
	Customer(int cid , String name, String add){
		this(cid, name);
		this.add= add;
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Customer c1 = new Customer(101);
		Customer c2 = new Customer(101 , "Gungun");
		Customer c3 = new Customer(101, "Gungun", "1234");
		System.out.println(c1.cid);
		System.out.println(c2.name);
		System.out.println(c3.add);
		
		

	}

}
