// Thread to print odd numbers
class OddThread implements Runnable {
    @Override
    public void run() {
        for(int i = 1; i <= 10; i += 2) {
            System.out.println("Odd: " + i);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

// Thread to print even numbers
class EvenThread implements Runnable {
    @Override
    public void run() {
        for(int i = 2; i <= 10; i += 2) {
            System.out.println("Even: " + i);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

// Main class
public class OddEvenThreads {
    public static void main(String[] args) {
        Thread odd = new Thread(new OddThread());
        Thread even = new Thread(new EvenThread());
        
        odd.start();
        even.start();
    }
}
