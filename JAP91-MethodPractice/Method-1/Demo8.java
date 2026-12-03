class Demo8
{
    //WAM to return max digit from given number
    int maxDigit(int n)
   { 
      int max=0;
      while(n!=0)
      {
         int last = n%10;
         n/=10;
         if(last>max)
         {
           max = last;
         }
      }
        return max;
   } 
}