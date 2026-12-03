//write a method to return sum of digit by using recursion
class Demo
{
   int sumOfDigit(int n)
   {
     if(n==0)
        return 0;

     return sumOfDigit(n/10)+(n%10);
   }
}
class MainClass
{
   public static void main(String[] args)
   {
      Demo d1 = new Demo();
       int ans = d1.sumOfDigit(123);
      System.out.println(ans);
   }
}