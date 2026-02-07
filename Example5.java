package IntefaceEx;
import java.util.*;

public class Example5 {
	public static void main(String[] args) {
		int[] arr = {10,20,30,04,90};
		
		
        Arrays.stream(arr).filter(x->x%2==1).forEach(System.out::println);

        List<String> list = Arrays.asList("Dinga", "Tinga", "Shubhi", "Chenga", "shubhna", "Dingi");
        list.stream().filter(x-> x.startsWith("A")).forEach(System.out::println);
        list.stream().map(String::toUpperCase).forEach(System.out::println);
        list.stream().map(String::toLowerCase).filter(x-> x.length()>3).forEach(System.out::println);
	}

	 
	
	
	
	
	
	
	
	
}