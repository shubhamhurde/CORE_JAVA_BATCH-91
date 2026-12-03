//no argument with return value
class Demo103
{
  int a,b;
  int add()
  {
     return a+b;
  }
}
class MainClass103
{
  public static void main(String[] args)
  {
    Demo103 d1 = new Demo103();
    d1.a = 10;
    d1.b = 20;
    int ans = d1.add();
    System.out.println(ans);
    System.out.println(d1.add());
  }
}