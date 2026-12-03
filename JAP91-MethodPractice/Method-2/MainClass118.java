//wam check given is strong or not 
class Demo118
{
    Boolean checkNumIsStrong(int n)
    {
         int temp = n;
         int sum = 0;
         while(temp!=0)
         {
            int fact = 1;
            int digit = temp/10;
            for(int i=1; i<=digit; i++)
            {
               fact*=i;
            }
            sum+=fact;
            temp/=10;
         }
        return sum==n;
    }
}
class MainClass118
{
    public static void main(String[] args)
    {
          Demo118 d1 = new Demo118();
          int ans = d1.checkNumIsStrong(1);
          System.out.println(ans);
    }
}