import java.util.Arrays;
class arr9
{
     //WAP to shift last element to first 
     public static void main(String[] args)
     {
        int a[] = {1,2,3,4,5,6,7,8,9,10};
        int temp = a[a.length-1];
   
        for(int i=a.length-2; i>=0; i--)
          a[i+1] = a[i];

       a[0]=temp;
       System.out.println(Arrays.toString(a));
     }
}