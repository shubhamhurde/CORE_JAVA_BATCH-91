class Demo9
{
  //WAM to reverse a number
  
   int reverseNumber(int n)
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