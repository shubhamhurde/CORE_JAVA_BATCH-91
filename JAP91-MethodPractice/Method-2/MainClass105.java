//write a method to find last digit of given number
class Demo105
{
   int lastDigit(int n)
   {
       return n%10;
   }
}
class MainClass105
{
   public static void main(String[] args)
   {
      Demo105 d1 = new Demo105();
      int ans = d1.lastDigit(873452);
      System.out.println(ans);  
   }
}