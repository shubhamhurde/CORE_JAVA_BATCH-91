class arr4
{
     //WAP to display avg of odd and even elements of an array
     public static void main(String[] args)
     {
        int a[] = {1,2,3,4,5,6,7,8,9};
        int sumEven = 0;
        int sumOdd = 0;
        int count = 0;

        for(int i=0; i<a.length; i++)
        {
            if(a[i]%2==0)
            {   sumEven+=a[i];
                count++;
            }
            else
            {
               sumOdd+=a[i];
            }
        }
        double avgEven = sumEven/(double)count;
        double avgOdd = sumOdd/(double)(a.length-count);
        System.out.println("Avg of even no: "+avgEven);
        System.out.println("Avg of odd no: "+avgOdd);
     }
}