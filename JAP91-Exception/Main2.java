//IllegalException
class Student {
    private Student() {
        System.out.println("Student constructor");
    }
}

public class Main2 {
    public static void main(String[] args) {
        try {
            Student s = Student.class.newInstance();
        } catch (InstantiationException e) {
            System.out.println("Cannot create object");
        } catch (IllegalAccessException e) {
            System.out.println("Access denied");
        }
    }
}