//user dfine cunsructor 
class Demo3 
{
   int a,b;
   Demo3()
   {
     a=10;
     b=20;
     System.out.println("Default constructor called");
   }
   Demo3(int a, int b)
   {
     this.a = a;
     this.b = b;
     System.out.println("user define constructor called");
   }
   void display()
   {
     System.out.println("a="+a+"b="+b);
   }
}
class MainClass3
{
   public static void main(String args[])
   {
      Demo3 d1 = new Demo3();
      Demo3 d2 = new Demo3(100, 200);
      Demo3 d3 = new Demo3(200, 300);
   
      d1.display();
      d2.display();
      d3.display();
   }
}