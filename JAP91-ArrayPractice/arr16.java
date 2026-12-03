import java.util.Arrays;
class arr16
{
    //WAP to shift selective elements the first
    public static void main(String[] args)
    {
        int a[] = {10,20,30,40,50,60,70,80,90,100};
        shiftAtFirst(a,6,8);
        System.out.println(Arrays.toString(a);
    }
    private static void shiftAtFirst(int a[], int start, int end)
    {
          reverse(a,start, end);
          reverse(a, 0, start-1);
          reverse(a, 0, end);
    }
    private static void reverse(int a[], int start, int end)
    {
        while(start<end)
        {
           int temp = a[start];
           a[start] = a[end];
           a[end] = temp;

           start++;
           end--; 
        }
    }
}