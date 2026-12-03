class Demo13
{
    //Write a method to check given number is prime or not
   
    Boolean numberIsPrime(int n)
    {
      if(n==0||n==1) 
          return false;
      else
          for(int i=2; i<=n/2; i++)
              if(n%i==0)
                 return false;
              

             return true;
    }
}