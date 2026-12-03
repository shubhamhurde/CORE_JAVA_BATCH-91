class Demo2
{
   //WAP to find first digit of given number
   
    int firstDigit(int n)
    {
       while(n>9)
          n/=10;
       return n;
    }
}