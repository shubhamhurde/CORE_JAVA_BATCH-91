//Write a method to find sum of digit of a given number
class Demo109
{
   int sumOfDigit(int n)
   {
       int sum = 0;
       while(n!=0)
       {
          sum += n%10;
          n/=10;
       }
       return sum;
   }
}
class MainClass109
{
   public static void main(String[] args)
   {
     Demo109 d1 = new Demo109();
     int ans = d1.sumOfDigit(123);
     System.out.println(ans);
   }
}