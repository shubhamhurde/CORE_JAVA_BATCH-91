//with argument with return value
class Demo104
{
    int add(int a, int b)
    {
      return a+b;
    }
}
class MainClass104
{
    public static void main(String[] args)
    {
      Demo104 d1 = new Demo104();
      System.out.println(d1.add(10, 20));
      System.out.println(d1.add(15, 20));
      System.out.println(d1.add(10, 30));
    }
}
