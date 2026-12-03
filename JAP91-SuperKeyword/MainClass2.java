//super with constructor
class Parent {
    Parent() {
        System.out.println("Parent constructor");
    }
}

class Child extends Parent {
    Child() {
        super();
        System.out.println("Child constructor");
    }

}
class MainClass2
{
   public static void main(String[] args) {
        Child c = new Child();
    }
}