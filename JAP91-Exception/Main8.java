//NullPointerException
public class Main8 {
    public static void main(String[] args) {
        String name = null;

        try {
            System.out.println(name.length());
        } catch (NullPointerException e) {
            System.out.println("Object reference is null");
        }
    }
}