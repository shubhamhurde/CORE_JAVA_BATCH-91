//by using anonymous way
class Demo2
{
  static int a,b;
  void display()
  {
    System.out.println("a="+a+" b="+b);
  }
}
class MainClass2
{
  public static void main(String[] args)
  {
    Demo2 d1 = new Demo2 ();//referenced object
    d1.a = 10;
    d1.b = 20;
    d1.display();//10 20
    new Demo2().a = 100;//unreferenced object
    new Demo2().b = 200;//unreferenced object
    new Demo2().display();//unreferenced object //a=0 n=0
  }
}