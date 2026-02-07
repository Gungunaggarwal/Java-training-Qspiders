package hasarelation2;
//
//class Lib {
//	String name;
//	String namee;
//
//	public String getNamee() {
//		return namee;
//	}
//
//	public void setNamee(String namee) {
//		this.namee = namee;
//	}
//
//	public String getName() {
//		return name;
//	}
//
//	public void setName(String name) {
//		this.name = name;
//	}
//	book b = new book();
//	void display() {
//		System.out.println("Total " + b.total);
//		System.out.println("Name 1 " + name);
//		System.out.println("Name 2 " + namee);
//	}
//	
//	
//
//}
//class book{
//	int total = 20;
//}
//public class Library{
//	public static void main(String[] args) {
//		Lib l = new Lib();
//		l.setName("Harry potter");
//		l.setNamee("Stranger Things");
//		l.display();
//		
//	}
//}



class Librar {
    private Book[] books = {
        new Book("Gitanjali shree"), 
        new Book("Gitanjali shr") 
    };
    public void displayBooks(){
        System.out.println("Available books: ");
        for(Book b: books){
            System.out.println(b.getName());
        }
    }
}
public class Library{
    public static void main(String[] args) {   
        Librar l = new Librar();
        l.displayBooks();
    }
}
class Book{
    String name;
    public String getName() {
        return this.name;
    }
    Book(String name){
        this.name = name;
    }
}
