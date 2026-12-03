//Two arrays merge
import java.util.Arrays;
class arr26
{
     public static void main(String[] args)
     {
       int a[] = {5,4,3,2,1};
       int b[] = {11,6,12,14,9,10,7};
       int c[] = merge(a, b);
       System.out.println(Arrays.toString(c));
     }
     private static int[] merge(int a[], int b[])
     {
        int c[] = new int[a.length + b.length];
        for(int i=0; i<a.length; i++)
              c[i] = a[i];
        for(int i=0; i<b.length; i++)
              c[a.length+i] = b[i];
        return c;
     }
}