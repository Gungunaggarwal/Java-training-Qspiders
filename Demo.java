package IntefaceEx;

interface Calci {
    void add(int n);
    void printEven();
}


class Demo implements Calci {
    int[] arr = new int[5];
    int index = 0;

    public void add(int n) {
        arr[index++] = n;
    }

    public void printEven() {
        for (int i = 0; i < index; i++) {
            if (arr[i] % 2 == 0) {
                System.out.println(arr[i]);
            }
        }
    }

    public static void main(String[] args) {
        Calci obj = new Demo();

        obj.add(10);
        obj.add(5);
        obj.add(20);
        obj.add(7);
        obj.add(30);

        System.out.println("Even numbers:");
        obj.printEven();
    }
}
