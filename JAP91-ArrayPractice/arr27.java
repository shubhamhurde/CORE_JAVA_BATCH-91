//Mergin tow arrays
import java.util.Arrays;
class arr27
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
        int i = 0, j = 0, k = 0;
        while(i<a.length && j<b.length)
        {
          c[k++] = a[i++];
          c[k++] = b[j++];
        }
        while(i<a.length)
           c[k++] = a[i++];
        while(j<b.length)
           c[k++] = b[j++];
        return c;
     }
}