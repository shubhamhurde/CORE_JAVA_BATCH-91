//write a method to check given number is palindrom or not
class Demo117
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
       return n==rev;
    }
}
class MainClass117
{
   public static void main(String args[])
   {
       Demo117 d1 = new Demo117();
       Boolean ans = d1.checkPalindrome(121);
       System.out.println(ans);
   }
}