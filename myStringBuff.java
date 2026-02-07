package objectcls;

public class myStringBuff {
	public static void main(String[] args) {
		StringBuffer sb = new StringBuffer("Hello");
		System.out.println(sb.capacity());
		System.out.println(sb.length());
		System.out.println(sb.append(false));
		System.out.println(sb.insert(5, false));
		System.out.println(sb.reverse());
		System.out.println(sb.charAt(1));
		System.out.println(sb.indexOf("hello"));
		System.out.println(sb.lastIndexOf("hi"));
		System.out.println(sb.delete(2, 5));
		System.out.println(sb.replace(1, 3, "hello"));
		System.out.println(sb.reverse());
		sb.setCharAt(1, 'c' );
		System.out.println(sb);
		
	}

}
