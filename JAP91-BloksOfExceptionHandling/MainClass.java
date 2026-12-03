class MainClass {
    public static void main(String[] args) {
        System.out.println("Program Started");

        String s1[] = {"123", "234", "A34", "45D"};
        int value = 0;

        try {
            value = Integer.parseInt(s1[4].substring(1));
        } catch (NullPointerException e) {
            System.out.println(e);
            System.out.println("catch block 1 called");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println(e);
            System.out.println("catch block 2 called");
        } catch (NumberFormatException e) {
            System.out.println(e);
            System.out.println("catch block 3 called");
        } catch (Exception e) {
            System.out.println(e);
            System.out.println("catch block 4 called");
        }

        System.out.println("Value = " + value);
        System.out.println("Program Ended");
    }
}
