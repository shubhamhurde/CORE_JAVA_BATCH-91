//write a method to return revers number by recursion
class Demo3
{
   int reverseNum(int n, int rev)
   {
      if(n==0)
        return rev;
 
      return reverseNum(n/10, rev*10 + n%10);
   }
}
class MainClass3
{
   public static void main(String args[])
   {
       Demo3 d3 = new Demo3();
       int ans = d3.reverseNum(123, 0);
       System.out.println(ans);
   }
}