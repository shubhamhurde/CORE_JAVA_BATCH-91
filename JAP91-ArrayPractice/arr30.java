//WAP to BubbleSort Algorithm
import java.util.Arrays;
class arr30
{
   public static void main(String[] args)
   {
      int a[] = {19 , 4 , 10 , 3 , 5 , 1 , 12 , 16 , 3 , 0 , 8};
              //[1 , 1 , 3 , 3 , 4 , 5 , 8 , 10 , 12 , 16 , 19]
              // j  
              //    (j+1)
      bubbleSort(a);    
      System.out.println(Arrays.toString(a));
   }
   private static  void bubbleSort(int a[])
   {
      for(int i = 0; i<a.length-1; i++)  
         for(int j = 0; j<a.length-i-1; j++)
            if(a[j]>a[j+1])
            {
               int temp = a[j];;
               a[j] = a[j+1];
               a[j+1] = temp;
            }
   }
}