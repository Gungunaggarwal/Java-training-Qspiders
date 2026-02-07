package objectcls;

public class Stringg {
	public static void main(String[] args) {
		String s1 = "hai";
		String s2 = "bye";
		String s4=s2;
		String a = "Ant";
		String b = "ant";
		System.out.println(s1==s2);//compares reference
		System.out.println(s1.equals(s2));//compares content
		String s3 = new String("hai");
		System.out.println(s1==s3);//compares address
		System.out.println(s1.equals(s3));//compare content
		System.out.println(s2==s4);
		s4="hello";
		System.out.println(s2==s4);
		System.out.println(a.equalsIgnoreCase(b));
	}

}
