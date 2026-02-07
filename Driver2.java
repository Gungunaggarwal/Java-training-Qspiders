package hasarelation2;

public class Driver2 {
    public static void main(String[] args) {
        Computer c = new Computer();  

        // Computer c = new Computer(new CPU("Intel 17"), new RAM(18));

        System.out.println(c.getC().getProcessor());
        System.out.println(c.getR().getRam());
    }
}
class Computer{
    private CPU c = new CPU("ABC");
    private RAM r = new RAM(4);

    // private CPU c;
    // private RAM r;
    // Computer(CPU c, RAM r){
    //     this.c = c;
    //     this.r = r;
    // }

    public CPU getC(){
        return c;
    }
    public RAM getR(){
        return r;
    }
}
class CPU{
    String processor;
    public String getProcessor(){
        return processor;
    }
    CPU(String processor){
        this.processor = processor;
    }
}
class RAM{
    int ram;
    public int getRam(){
        return ram;
    }
    RAM(int ram){
        this.ram = ram;
    }
}