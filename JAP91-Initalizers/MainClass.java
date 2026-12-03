//example of initializer instance and static block
class Demo
{
   {
     System.out.println("Instance block called");
   }

   static
   {
    System.out.println("Static block called");
   }
   
   int a, b;
   Demo()	
   {
    System.out.println("default constructor called");
   }
 
   void display()
   {
    System.out.println("a="+a+"b="+b);
   }
}
class MainClass
{
   public static void main(String[] args)
   {
      Demo d1 = new Demo();
      Demo d2 = new Demo();
      Demo d3 = new Demo();
      d1.display();
      d2.display();
      d3.display();
   }
}