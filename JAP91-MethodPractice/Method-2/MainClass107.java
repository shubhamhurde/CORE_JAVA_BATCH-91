//WAM to find first digit of a given number
class Demo107
{
   int findFirstDigit(int n)
   {
      while(n>9)
      {
        n/=10;
      }  
      return n;
   }
}
class MainClass107
{
   public static void main(String args[])
   {
      Demo107 d1 = new Demo107();
      int ans = d1.findFirstDigit(12546);
      System.out.println(ans);
   }
}