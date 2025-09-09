// Class that implements Runnable
class NumberThread implements Runnable {
    @Override
    public void run() {
        for(int i = 1; i <= 10; i++) {
            System.out.println(i);
            try {
                Thread.sleep(500); // pause for 500ms
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

// Main class
public class PrintNumbers {
    public static void main(String[] args) {
        Thread t = new Thread(new NumberThread());
        t.start();
    }
}
