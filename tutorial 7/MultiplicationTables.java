// Thread to print multiplication table of 5
class Table5 implements Runnable {
    @Override
    public void run() {
        for(int i = 1; i <= 10; i++) {
            System.out.println("5 x " + i + " = " + (5 * i));
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

// Thread to print multiplication table of 10
class Table10 implements Runnable {
    @Override
    public void run() {
        for(int i = 1; i <= 10; i++) {
            System.out.println("10 x " + i + " = " + (10 * i));
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

// Main class
public class MultiplicationTables {
    public static void main(String[] args) {
        Thread t1 = new Thread(new Table5());
        Thread t2 = new Thread(new Table10());
        
        t1.start();
        t2.start();
    }
}
