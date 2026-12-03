//Same package mein kaunse members accessible hain, ye check karega.

package college;

public class Student {
    private int a = 10;
    int b = 20;              // default
    protected int c = 30;
    public int d = 40;

    public void displayPrivate() {
        System.out.println("Private a = " + a);
    }

    public void displayAll() {
        System.out.println("Private: " + a);
        System.out.println("Default: " + b);
        System.out.println("Protected: " + c);
        System.out.println("Public: " + d);
    }

    public static void main(String[] args) {
        Student s = new Student();

        // System.out.println(s.a); // Error: private

        System.out.println("Default: " + s.b);
        System.out.println("Protected: " + s.c);
        System.out.println("Public: " + s.d);

        s.displayPrivate();
        s.displayAll();
    }
}