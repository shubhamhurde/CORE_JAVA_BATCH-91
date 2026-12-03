class arr3
{
     //WAP to display avg of odd element from an array
     public static void main(String[] args)
     {
        int a[] = {1,2,3,4,5,6,7,8,9};
        int sum = 0;
        int count = 0;

        for(int i=0; i<a.length; i++)
        {
            if(a[i]%2!=0)
            {   sum+=a[i];
                count++;
            }
        }
        double avg = sum/(double)count;
        System.out.println(avg);
     }
}