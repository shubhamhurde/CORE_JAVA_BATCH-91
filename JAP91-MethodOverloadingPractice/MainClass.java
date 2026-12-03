//1. Method Overloading
//Definition: Same method name + different parameter list.
class Demo
{
   void add(int a, int b)
   {
      System.out.println(a + b);
   }
   void add(int a, int b, int c)
   {
      System.out.println(a + b + c);
   }
}
class MainClass
{
   public static void main(String args[])
   {
      Demo d1 = new Demo();
      d1.add(10, 20);
      d1.add(10, 20, 30);
   }
}
//Both have the same method name add, but their parameters are different.
//So Java decides which method to execute based on the arguments: