import java.util.Arrays;
class arr8
{
   //WAP to shift first element at last
   public static void main(String[] args)
   {
      int a[] = {1,2,3,4,5,6,7,8,9};
      int temp = a[0];
      
      for(int i=1; i<a.length; i++)
         a[i-1] = a[i];

      a[a.length-1]=temp;
      System.out.println(Arrays.toString(a));
   }
}