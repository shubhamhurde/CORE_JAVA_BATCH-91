//write a method to return fractional of n by recursion
class Demo1
{
   int factorialOfN(int n)
   {
      if(n==0)
        return 1;

      return factorialOfN(n-1)*n;
   }
}
class MainClass1
{
    public static void main(String[] args)
    {
       Demo1 d1 = new Demo1();
       int ans = d1.factorialOfN(120);
       System.out.println(ans);
    }
}