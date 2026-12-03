//by using copy constructor
class Demo3
{
   int a,b;
   void display()
   {
     System.out.println("a="+a+" b="+b);
   }
   Demo3()
   {
     System.out.println("Default constructor called");
   }
   Demo3(Demo3 d1)
   {
     a=d1.a;
     b=d1.b;
      System.out.println("copy constructor called");
   }
}
class MainClass3
{
  public static void main(String[] args)
  {
    Demo3 d1 = new Demo3();
    d1.a = 40;
    d1.b = 50;
    Demo3 d2 = new Demo3(d1);
    d1.display();
    d2.display();
    System.out.println(d1 == d2);
  }
}