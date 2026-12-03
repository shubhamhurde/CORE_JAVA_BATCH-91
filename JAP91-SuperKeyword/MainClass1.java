//super with method
class Parent {
    void show() {
        System.out.println("Parent method");
    }
}

class Child extends Parent {
    void show() {
        System.out.println("Child method");
    }

    void display() {
        super.show();
        this.show();
    }

}
class MainClass1
{
    public static void main(String[] args) {
        Child c = new Child();
        c.display();
    }  
}