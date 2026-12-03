class Demo7
{
     int appendSumAtFirst(int n)
     {
     //WAP to shift sum of digit at last of digit    

        int sum=0, temp=n, power=1;
        while(temp!=0)
        {
          sum += temp%10;
          power*=10;
          temp/=10;
        }
        sum*=power;
        n+=sum;
        return n;
     }
}