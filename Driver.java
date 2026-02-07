package IntefaceEx;

import java.util.List;
import java.util.*;
class Employee {
	private int eid;
	private String name;
	private double sal;
	Employee(int eid, String name, double sal){
		this.eid=eid;
		this.name=name;
		this.sal=sal;
	}

int getEid() {
	return eid;
}
public void setEid(int eid) {
	this.eid=eid;
}
String getName() {
	return name;
}
public void setName(String name) {
	this.name=name;
}
double getSal() {
	return sal;
}
public void setSal(double sal) {
	this.sal=sal;
}
}
public class Driver{
	public static void main(String[] args) {
		List<Employee> list = new ArrayList<>();
		list.add(new Employee(1, "Dinga", 22000));
		list.add(new Employee(2, "Dingi", 34000));
		list.add(new Employee(3, "Dingu", 25000));
		List.stream.filter((x-> x.getSal()>25000)).forEach(System.out::println);
		
		
	}
	
}

	



