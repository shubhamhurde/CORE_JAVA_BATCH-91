//finalize method

class MainClass3 {
    public static void main(String[] args) {
        System.out.println("Program Started");

        for (int i = 1; i <= 10; i++) {
            new MainClass3();
        }

        System.gc();

        System.out.println("Program Ended");
    }

    @Override
    protected void finalize() {
        System.out.println("finalize method called");
    }
}
