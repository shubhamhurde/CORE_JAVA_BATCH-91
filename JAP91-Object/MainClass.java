//by using new keyword
class Demo
{
     int a,b;
     void display()
     {
        System.out.println("a="+a+" b="+b);
     }
     public boolean equals(Object o)
     {
        Demo d1 = (Demo)o;
        if(a == d1.a)
           if(b == d1.b)
              return true;
        return false;
     }
}
class MainClass
{
  public static void main(String args[])
  {
     Demo d1 = new Demo();
     Demo d2 = new Demo();
     d1.display();
     d2.display();
     System.out.println(d1==d2);
     System.out.println(d1.equals(d2));
  }
}