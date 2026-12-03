//method overriding
class Demo1
{
   void m1()
   {
      System.out.println("m1 method of Demo1");
   }
}
class Demo2 extends Demo1
{
   @Override
   void m1()
   {
     System.out.println("m1 method of Demo2");
   }
}
class MainClass
{
   public static void main(String[] args)
   {
     Demo1 d1 = new Demo1();
     d1.m1();                //m1 method of Demo1
  
     Demo2 d2 = new Demo2();
     d2.m1();                //m1 method of Demo2
 
     Demo1 d3 = new Demo2();
     d3.m1();                //"m1 method of Demo2 [runtime par child ka method chalega]
   }
}