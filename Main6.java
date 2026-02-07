package inheritance;

public class Main6 {
	public static void main(String[] args) {
		Dog d = new Dog();
		Animal a = d;
		if(a instanceof Cat) {
		Cat c = (Cat)a;
		c.meow();}
		else {
		Dog d1 = (Dog)a;
		d1.bark();}
	}
	

}
class Animal{
	
}
class Dog extends Animal{
	void bark() {
		System.out.println("Bark");
	}
}
class Cat extends Animal{
	void meow() {
		System.out.println("Meow");
	}
}