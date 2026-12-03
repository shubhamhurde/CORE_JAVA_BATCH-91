class Demo16
{
   int nthPalindrome(int n)
   {
     int count = 0;
     int num = 1;
     while(true)
     {
       int rev = 0, temp = num;
       while(temp!=0)
       {
         rev*=10;
         rev+=temp%10;
         temp/=10;
       }
       
       if(num == rev)
          count++;

       if(count==n)
       {
          return num;
       }
       num++;
     }
   }
}  