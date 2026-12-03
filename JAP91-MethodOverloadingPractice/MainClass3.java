//6. Very important: Exact match gets priority
class Demo3
{
   void show(double x)
   {
      System.out.println("double");
   } 

   void show(int x)
   {
      System.out.println("int");
   }
}
class MainClass3
{
   public static void main(String args[])
   {
      Demo3 d1 = new Demo3();
      d1.show(5);
      
   }
}