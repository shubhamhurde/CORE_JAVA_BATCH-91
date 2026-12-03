import java.util.Arrays;
class arr10
{
   //WAP to swap first and last element from array
   public static void main(String[] args)
   { 
       int a[] = {1,2,3,4,5,6,7,8,9};
       
          int temp = a[0];
          a[0] = a[a.length-1];
          a[a.length-1] = temp;    
       System.out.println(Arrays.toString(a));
   }
}