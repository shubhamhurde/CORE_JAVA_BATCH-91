///write a program to shift sum of digit at first 
class Demo112
{
    int shiftSumAtFirst(int n)
    {
       int temp = n;
       int sum = 0;
       int pow = 1;
       while(temp!=0)   
       {
          sum += temp%10;
          pow*=10;
          temp /= 10;
       }
      sum*=pow;
      n+=sum;
      return n;
    }
}
class MainClass112
{
    public static void main(String[] args)
    {
       Demo112 d1 = new Demo112();
       int ans = d1.shiftSumAtFirst(123);
       System.out.println(ans);
    }
}