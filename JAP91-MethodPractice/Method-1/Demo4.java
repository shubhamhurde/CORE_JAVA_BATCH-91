class Demo4
{
     //WAP to Find sum of digit of given number
      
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