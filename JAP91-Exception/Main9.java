//NumberFormatException
public class Main9 {
    public static void main(String[] args) {
        try {
            String s = "abc";

            int num = Integer.parseInt(s);

            System.out.println(num);
        } catch (NumberFormatException e) {
            System.out.println("Invalid number format");
        }
    }
}
