//write a method give nth prime number 
class Demo122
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
   int nthPrime(int n)
   {
      int count = 0;
      int num = 1;
      while(count!=n)
      {
        if(checkPrime(num))
        {
          count++;
        }
        if(count==n)
        {
          return num;
        }
       num++;
      }
      return -1;
   }
}
class MainClass122
{
   public static void main(String[] args)
   {
      Demo122 d1 = new Demo122();
      int ans = d1.nthPrime(4);
      System.out.println(ans);
   }
}