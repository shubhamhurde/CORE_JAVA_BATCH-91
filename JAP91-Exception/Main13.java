//IllegalThreadException

public class Main13 {
    public static void main(String[] args) {
        try {
            Thread t = new Thread(() -> {
                System.out.println("Thread is running");
            });

            t.start();
            t.start();  // Starting the same thread again

        } catch (IllegalThreadStateException e) {
            System.out.println("Thread cannot be started again");
        }
    }
}
