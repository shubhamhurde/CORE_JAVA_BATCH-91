//no argument no return value 
class Demo101
{
   int a,b;
   void add()
   {
     System.out.println(a+b);
   }
}
class MainClass101
{
   public static void main(String[] args)
   {
     Demo101 d1 = new Demo101();
     d1.a = 10;
     d1.b = 20;
     d1.add();
   }
}