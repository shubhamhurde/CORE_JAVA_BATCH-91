//write a method to shift last digit at first
class Demo115
{
   int lastDigitAtFirst(int n)
   {
      int last = n%10;
      n/=10;
      int temp = n;
      while(temp!=0)
      {
        last*=10;
        temp/=10;
      }
      n+=last;
      return n; 
   }
}
class MainClass115
{
  public static void main(String args[])
  {
      Demo115 d1 = new Demo115();
      int ans = d1.lastDigitAtFirst(251237);
      System.out.println(ans);
  }
}