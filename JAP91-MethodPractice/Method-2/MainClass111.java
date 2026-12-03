//write a methode to shift sum of digit at last of degit
class Demo111
{
   int sumAtLast(int n)
   {
      int temp = n;
      int sum = 0;
      while(temp!=0)
      {
         sum+=temp%10;
         temp/=10;
      }
     n*=(sum<10)?10:100;
     n+=sum;
     return n;
   }
}
class MainClass111
{
   public static void main(String[] args)
   {
      Demo111 d1 = new Demo111();
      int ans = d1.sumAtLast(123);
      System.out.println(ans);
   }
}