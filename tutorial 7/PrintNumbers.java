
class NumberThread implements Runnable {
    
    public void run() {
        for(int i = 1; i <= 10; i++) {
            System.out.println(i);
           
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
