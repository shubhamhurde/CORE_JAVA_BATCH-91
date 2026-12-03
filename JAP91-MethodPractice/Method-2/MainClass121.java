//write a method to return Nth palindrome
class Demo121
{
    Boolean checkPalindrome(int n)
    {
       int temp = n; 
       int rev = 0;
       while(temp!=0)
       {
           rev*=10;
           rev+=temp%10;
           temp/=10;
       }
       return rev==n;
    }
    
    int nthPalindrome(int n)
    {
       int count = 0;
       int num = 1;
       
       while(count!=n)
       {
         if(checkPalindrome(num))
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
class MainClass121
{
   public static void main(String[] args)
   {
      Demo121 d1 = new Demo121();
      int ans = d1.nthPalindrome(10);
      System.out.println(ans);
   }
}