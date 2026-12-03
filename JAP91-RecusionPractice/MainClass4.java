//write a method to return maximum digit from given number by using recursion
class Demo4
{
   int maxDigitInNum(int n, int max)
   {
      if(n==0)
         return max;
     
      return maxDigitInNum(n/10, Math.max(max, n%10));
     
   }
}
class MainClass4
{
   public static void main(String[] args)
   {
       Demo4 d1 = new Demo4();
       int ans = d1.maxDigitInNum(123989321, 0);
       System.out.println(ans);
   }
}