//write a method to return sume of n by using recursion
class Demo2
{
   int sumOfN(int n)
   {
      if(n==0)
         return 0;
  
      return sumOfN(n-1)+n;
   }
}
class MainClass2
{
   public static void main(String args[])
    {
      Demo2 d1 = new Demo2();
      int ans = d1.sumOfN(3);
      System.out.println(ans);
    }
}