package LinkedListExample;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;

class Customer {
    String name;
    int cid;

    Customer(int cid, String name) {
        this.cid = cid;
        this.name = name;
    }

    int getCid() {
        return cid;
    }

    String getCname() {
        return name;
    }

}

public class VectorList {
    static void displayDetail(Vector<Customer> list) {
        for (Customer cust : list) {
            System.out.println(cust.getCid() + " -> " + cust.getCname());
        }
    }
    public static void main(String[] args) {
        Vector<Customer> c = new Vector<>();
        c.add(new Customer(101, "Aman"));
        c.add(new Customer(102, "Arman"));
        c.add(new Customer(103, "Armani"));
        c.add(new Customer(104, "Armanika"));
        c.add(new Customer(105, "Armanikaa"));

        Iterator<Customer> it = c.iterator();
        while (it.hasNext()) {
            Customer cust = it.next();
            if (cust.getCid() == 101 || cust.getCname() == "Armani") {
                it.remove();
            }
        }
        displayDetail(c);
 
    }
}
