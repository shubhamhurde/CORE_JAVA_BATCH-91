class Demo12
{
  //Write to method to check given number is palindrome or not
  Boolean checkPalindrome(int n)
  {
     int sum = 0, temp = n;   
     while(temp!=0)
     {
         sum*=10;
         sum+=temp%10;
         temp/=10;
     }
    return sum==n;
  }
}