//by using singleton pattern
class Demo5
{
   int a, b;
   // The single instance created inside the class
   private static Demo5 d1 = new Demo5(); 
   
   void display()
   {
      System.out.println("a=" + a + " b=" + b);
   }
   
   private Demo5(){} // Private constructor prevents external instantiation
   
   public static Demo5 getObject()
   {
     return d1;
   }
}

class MainClass5 { 
    public static void main(String[] args) 
    { 
        // FIX: Get the single instance via the public static method
        Demo5 d1 = Demo5.getObject(); 
        d1.a = 10; 
        d1.b = 20; 
        d1.display(); // Output: a=10 b=20
        
        // Get the same single instance again
        Demo5 d2 = Demo5.getObject();
        d2.display(); // Output: a=10 b=20 (Values are retained!)
        
        // This will print TRUE because d1 and d2 point to the exact same object in memory
        System.out.println(d1 == d2); 
    }
}