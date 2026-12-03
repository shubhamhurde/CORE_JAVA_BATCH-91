class MainClass1 {
    public static void main(String[] args) {
        System.out.println("Program Started");

        String s1[] = {"123", "234", "A34", "45D"};
        int value = 0;

        try {
            value = Integer.parseInt(s1[4].substring(0, 1));
        } catch (NullPointerException|
                 ArrayIndexOutOfBoundsException|
                 NumberFormatException|
                 StringIndexOutOfBoundsException e) {
            System.out.println(e);
        } 
        System.out.println("Value = " + value);
        System.out.println("Program Ended");
    }
}
