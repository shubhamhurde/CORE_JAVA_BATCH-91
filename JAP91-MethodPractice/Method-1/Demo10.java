class Demo10
{
   //WAM to shift last degit at first
   int shiftLastDigitAtFirst(int n)
   {
      int last=0;
      last = n%10;
      n/=10;
      int temp = n;
      while(temp!=0)
      {
         last*=10;
         temp/=10;
      }
      n+=last;
      return n;
   }
}