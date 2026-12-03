// InstantiationException

abstract class Student {
    abstract void display();
}

public class Main1 {
    public static void main(String[] args) {
        try {
            Student s = (Student) Student.class.newInstance();
        } catch (InstantiationException e) {
            System.out.println("Cannot create object");
        } catch (IllegalAccessException e) {
            System.out.println("Access denied");
        }
    }
}