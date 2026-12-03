//write a method to revers a number
class Demo114
{
   int reversNum(int n)
   { 
      int rev = 0;
      while(n!=0)
      {
        rev*=10;
        rev+=n%10;
        n/=10;
      }
      return rev;
   }
}
class MainClass114
{
   public static void main(String args[])
   {
      Demo114 d1 = new Demo114();
      int ans = d1.reversNum(123);
      System.out.println(ans);
   }
}