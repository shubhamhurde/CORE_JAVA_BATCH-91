class Demo
{
   int a,b;
   void display()
   {
      System.out.println(a + b);
   }
   Demo()
   {
      a = 100;
      b = 200;
      System.out.println("constructor called");
   }
}
class MainClass
{
   public static void main(String[] args)
   {
       Demo d1 = new Demo();
       d1.display();
       Demo d2 = new Demo();
       d2.display();
   }
}