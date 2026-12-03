//write a method given number is prime or not  
class Demo119
{
   Boolean checkPrime(int n)
   {
      for(int i=2; i<=n/2; i++)
      {
           if(n%i==0)
              return false; 
      }
      return true;
   }
}
class MainClass119
{
   public static void main(String[] args)
   {
      Demo119 d1 = new Demo119();
      Boolean ans = d1.checkPrime(8);
      System.out.println(ans);
   }
}