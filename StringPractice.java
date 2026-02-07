package objectcls;

public class StringPractice {
	public static void main(String[] args) {
		String a="Cat";
		String b = "Dog";
		String c = "my name is ";
		System.out.println(a.concat(b));
		System.out.println(a.length());
		System.out.println(a.charAt(2));
		System.out.println(a.compareTo(b));
		System.out.println(a.equals(b));
		System.out.println(a.startsWith("Cat"));
		System.out.println(a.endsWith("t"));
		System.out.println(a.toUpperCase());
		System.out.println(a.toLowerCase());
		System.out.println(a.trim());
		String[] s1 = c.split("name");
		System.out.println(s1);
		System.out.println(a.replace(a, b));
		
		
		
	}

}
