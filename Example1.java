package LinkedListExample;

import java.util.Iterator;
import java.util.LinkedList;

class Emp {
    private int eid;
    private String ename;
    Emp(int eid, String ename){
        this.eid = eid;
        this.ename = ename;
    }
    int getId(){
        return eid;
    }
    String getEname(){
        return ename;
    }
    @Override
    public String toString(){
        return eid + " -> " + ename;
    }
}
public class Example1{
    public static void main(String[] args) {
        LinkedList<Emp> l = new LinkedList<>();
        l.add(new Emp(101, "Aman"));
        l.add(new Emp(102, "Rahul"));
        l.add(new Emp(103, "Ritika"));

        Iterator<Emp> it= l.iterator();
        while(it.hasNext()){
            Emp emp = it.next();
            if(emp.getId()==101){
                it.remove();
            }
        }
        for(Emp emp: l){
            System.out.println(emp.getId()+" -> "+emp.getEname());
        }
    }
}