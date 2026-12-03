//Wam to find second last digit of a number
class Demo108
{
  int secondDigit(int n)
  {
      while(99<n)
      {
         n/=10;
      } 

     return n%10;
  }
}
class MainClass108
{
  public static void main(String[] args)
  {
      Demo108 d1 = new Demo108();
      int ans = d1.secondDigit(45862);
      System.out.println(ans);
  }
}