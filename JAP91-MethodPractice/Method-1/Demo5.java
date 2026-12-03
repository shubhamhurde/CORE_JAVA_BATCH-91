
class Demo5
{
     //WAP to find avg of digit from given number  
 
    double avgOfDigit(int n)
    {
        int sum = 0;
        int count = 0;

        while (n != 0)
        {
            sum += n % 10;
            n /= 10;
            count++;
        }

        return sum / (double) count;
    }
}