//Write a method to return max digit from number
class Demo113
{
   int maxDigit(int n)
   {
     int max = 0;
     while(n!=0)
     {
        max = Math.max(n%10, max);
        n/=10;
     }
     return max;
   }  
}
class MainClass113
{
   public static void main(String[] args)
   {
      Demo113 d1 = new Demo113();
      int ans = d1.maxDigit(1234576541);
      System.out.println(ans);
   }
}