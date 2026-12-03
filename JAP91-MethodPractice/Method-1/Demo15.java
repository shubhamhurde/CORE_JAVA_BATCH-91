class Demo15
{
   Boolean checkArmstrong(int n)
   {
       int sum=0, temp=n, power=0;
       while(temp!=0)
       {
         power++;
         temp/=10;
       }

       temp=n;
       while(temp!=0)
       {
         sum+=Math.pow(temp%10, power);
         temp/=10;
       }
       return sum == n;
   }
}