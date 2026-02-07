package methodchaining;

public class Task2 {


	String name;
	int classs;
	
	int age;
	public Task2 setName(String name) {
		this.name = name;
		return this;
	}
	
	
	
	public Task2 setClasss(int classs) {
		this.classs = classs;
		return this;
	}
	
	public Task2 setAge(int age) {
		this.age = age;
		return this;
	}
	void display() {
		System.out.println("Name: " + name);
		System.out.println("Age: " + age);
		System.out.println("Class: " + classs);
		
		
	}
	public static void main(String[] args) {
		Task2 t = new Task2();
		t.setName("Gungun").setAge(15).setClasss(8).display();
		
	}
	


}
