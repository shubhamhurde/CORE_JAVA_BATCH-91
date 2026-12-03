//. Overloading with different data types
//You can also overload based on different parameter types.

class Demo1
{
   void show(int a)
   {
     System.out.println("int method");
   }
   void show(double a)
   {
      System.out.println("double method");
   }
}
class MainClass1
{
   public static void main(String[] args)
   {
      Demo1 d1 = new Demo1();
      d1.show(10);
      d1.show(10.2);
   }
}