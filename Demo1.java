package IntefaceEx;

import java.util.*;

@FunctionalInterface
public interface Calci {
    void showEven(List<Integer> list);
}

public class Demo1 {
    public static void main(String[] args) {

        // Lambda expression (functional programming)
        Calci c = (list) -> 
            list.stream()
                .filter(n -> n % 2 == 0)
                .forEach(System.out::println);

        List<Integer> nums = Arrays.asList(10, 15, 20, 7, 30);

        System.out.println("Even numbers:");
        c.showEven(nums);
    }
}
