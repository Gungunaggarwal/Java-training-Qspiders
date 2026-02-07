package inheritance;


public class Main8 extends Parent {
    static void demo(){
        System.out.println("from child demo..!");
    }
    public static void main(String[] args){
        Main8 c = new Main8();
        c.display();
    }
    void display(){
        demo(); // child demo
        super.demo(); // parent demo
    }
}





class Parent {
    static void demo(){
        System.out.println("from parent demo");
    }
}
