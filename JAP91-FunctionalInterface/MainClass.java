//Functional Interface
@FunctionalInterface
interface Demo
{
    void m1();
}

class MyDemo implements Demo
{
    public void m1()
    {
       System.out.println("Hello Java");
    }
}

class MainClass
{
   public static void main(String args[])
   {
      MyDemo d = new MyDemo();
      d.m1();
   }
}