//wam to find average of digit from given number
class Demo110
{
   double avgOfDigit(int n)
   {
      int sum = 0;
      int count = 0;
      while(n!=0)
      {
         sum+=n%10;
         n/=10;
         count++;
      }
      return sum/(double)count;
   }
}
class MainClass110
{
   public static void main(String[] args)
   {
      Demo110 d1 = new Demo110();
      double ans = d1.avgOfDigit(123);
      System.out.println(ans);
   }
}