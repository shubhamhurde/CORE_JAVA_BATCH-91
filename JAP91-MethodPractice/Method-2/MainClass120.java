//check a given number is Armstrong
class Demo120
{
     Boolean checkArmstrong(int n)
     {
       int count = 0;
       double sum = 0;
       int temp = n;
       while(temp != 0)
       {
         count++;
         temp /= 10;
       }
       temp = n;
       while(temp!=0)
       {
           sum +=Math.pow( temp%10, count);
           temp/=10;
       }
       return n==sum;
     }
}
class MainClass120
{
   public static void main(String args[])
   {
      Demo120 d1 = new Demo120();
      Boolean ans = d1.checkArmstrong(151);
      System.out.println(ans);
   }
}