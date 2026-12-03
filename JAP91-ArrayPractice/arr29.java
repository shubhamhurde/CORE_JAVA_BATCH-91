//WAP to  Exchange sort algorithm
import java.util.Arrays;
class arr29
{
    public static void main(String[] args)
    {
         int a[] = {19,44,10,3,5,1,12,16,3,0,8};
                 //[0,1,3,3,5,8,10,12,16,19,44]
                 //                      i
                 //                          j 
         exchangeSort(a); 
         System.out.print(Arrays.toString(a));
    }
    private static void exchangeSort(int a[])
    {
        for(int i=0; i<a.length-1; i++)
           for(int j=i+1; j<=a.length-1; j++)
              if(a[i]>a[j])
              {
                int temp = a[i];
                a[i] = a[j];
                a[j] = temp;
              }
    }
}

          