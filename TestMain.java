package Thread;

class Test implements Runnable{
    public void run(){
        System.out.println("Thread is running");
        System.out.println(Thread.currentThread().getName());
    }
}
public class TestMain{
    public static void main(String[] args) {
        Test t1 = new Test();
        Test t2 = new Test();
        Thread t = new Thread(t1);
        Thread tt = new Thread(t2);
        t.start();
        tt.start();
        t.run();
        tt.run();
    }
}