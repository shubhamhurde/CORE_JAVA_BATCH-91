//writ a method to shift first digit at last
class Demo116
{
   int firstDigitAtLast(int n)
   {
      int first=n, power=1;
      while(first>9)
      {
          first/=10;
          power*=10;
      }
      n%=power;
      n*=10;
      n+=first; 
      return n;
   }
}           
class MainClass116
{
  public static void main(String args[])
  {
      Demo116 d1 = new Demo116();
      int ans = d1.firstDigitAtLast(251237);
      System.out.println(ans);
  }
}                