//Merging two Sortet arrays 
import java.util.Arrays;

class arr28
{
    public static void main(String[] args)
    {
        int a[] = {10,20,30,40,50};
        int b[] = {3,7,15,22,25,30,31,32,41,43};

        int c[] = merge(a, b);

        System.out.print(Arrays.toString(c));
    }

    private static int[] merge(int a[], int b[])
    {
        int c[] = new int[a.length + b.length];

        int i = 0, j = 0, k = 0;

        while(i < a.length && j < b.length)
        {
            c[k++] = (a[i] < b[j]) ? a[i++] : b[j++];
        }

        while(i < a.length)
            c[k++] = a[i++];

        while(j < b.length)
            c[k++] = b[j++];

        return c;
    }
}