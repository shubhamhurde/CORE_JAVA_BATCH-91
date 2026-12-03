//WAM to fond secomd last digid of a number
class Demo106
{
    int secondLastDigit(int n)
    {
       return (n/10)%10;
    }
}
class MainClass106
{
    public static void main(String[] args)
    {
      Demo106 d1 = new Demo106();
      int ans = d1.secondLastDigit(2465465);
      System.out.println(ans);
    }
}