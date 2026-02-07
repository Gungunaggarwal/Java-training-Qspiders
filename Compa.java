package LinkedListExample;
import java.util.ArrayList;
import java.util.List;
import java.util.Collections;
public class Compa {
    public static void main(String[] args) {
        List<Chocolate> list = new ArrayList<>();
        list.add(new Chocolate(101, "Dairy Milk", 50));
        list.add(new Chocolate(103, "5-Star", 5));
        list.add(new Chocolate(102, "Kit-kat", 25));
        System.out.println("Before sorting");
        for(Chocolate c: list){
            System.out.println(c);
        }
        Collections.sort(list);
        System.out.println("After sorting the");
        for(Chocolate c: list){
            System.out.println(c);
        }
    }
}
class Chocolate implements Comparable<Chocolate>{
    int price, cid;
    String cname;
    Chocolate(int cid, String cname, int price){
        this.cid = cid;
        this.cname = cname;
        this.price = price;
    }
    public String toString(){
        return cid+", "+cname+", "+price;
    }
    // Override the compareTo method
    public int compareTo(Chocolate c){
        return this.cid - c.cid;
    }
}
