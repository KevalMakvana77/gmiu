class OddEven {
    private int limit;
    private int number = 1;

    public OddEven(int limit) {
        this.limit = limit;
    }

    public synchronized void printOdd() {
        while (number <= limit) {
            while (number % 2 == 0) {
                try {
                    wait();
                } catch (InterruptedException e) {
                    System.out.println("Error: " + e.getMessage());
                }
            }
            if (number <= limit) {
                System.out.println("Odd: " + number);
                number++;
                notify();
            }
        }
    }

    public synchronized void printEven() {
        while (number <= limit) {
            while (number % 2 != 0) {
                try {
                    wait();
                } catch (InterruptedException e) {
                    System.out.println("Error: " + e.getMessage());
                }
            }
            if (number <= limit) {
                System.out.println("Even: " + number);
                number++;
                notify();
            }
        }
    }
}

public class oddeven {
    public static void main(String[] args) {
        OddEven oddeven = new OddEven(10);

        Thread t1 = new Thread(() -> oddeven.printOdd());
        Thread t2 = new Thread(() -> oddeven.printEven());

        t1.start();
        t2.start();
    }
}
