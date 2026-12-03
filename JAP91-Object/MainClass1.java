//by using referenced
class Demo1
{
  int a,b;
  void display()
  {
    System.out.println("a="+a+" b="+b);
  } 
  
}
class MainClass1
{
  public static void main(String args[])
  {
     Demo1 d1 = new Demo1();
     Demo1 d2 = d1;
     d1.a=10;
     d2.b=20;
     d1.display();
     d2.display();
     System.out.println(d1==d2);
  }
}