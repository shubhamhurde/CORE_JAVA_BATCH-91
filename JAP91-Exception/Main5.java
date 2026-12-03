//InterruptedException
public class Main5 {
    public static void main(String[] args) {
        Thread t = new Thread(() -> {
            try {
                System.out.println("Thread sleeping...");
                Thread.sleep(5000);
                System.out.println("Thread awake!");
            } catch (InterruptedException e) {
                System.out.println("Thread interrupted!");
            }
        });

        t.start();
        t.interrupt();
    }
}