package hasarelation;

class Tyre {
    String brand = "MRF";
    int size = 15;
}

class Car {
    Tyre t1 = new Tyre();
    Tyre t2 = new Tyre();
    Tyre t3 = new Tyre();
    Tyre t4 = new Tyre();

    void show() {
        System.out.println("Car has 4 tyres");
    }
}

public class Main {
    public static void main(String[] args) {
        Car c = new Car();
        c.show();
    }
}
