//super with variable
class Parent
{
    int age = 50;
}
class Child extends Parent
{
    int age = 21;
   
    void display()
    {
       System.out.println(age);
       System.out.println(this.age);
       System.out.println(super.age);
    }
}
class MainClass
{
  public static void main(String[] args)
    {
       Child c = new Child();
       c.display();
    }
}