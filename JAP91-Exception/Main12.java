//StringIndexOutOfBound

public class Main12 {
    public static void main(String[] args) {
        try {
            String name = "Java";

            System.out.println(name.charAt(5));

        } catch (StringIndexOutOfBoundsException e) {
            System.out.println("Invalid string index");
        }
    }
}
