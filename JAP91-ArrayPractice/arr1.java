public class arr1
{
   //WAP to display sum of elements from array
   public static void main(String[] args)
   {
      int sum = 0;
      int a[] = {10,11,12,13,14,15,16,17,18,19,20};
      
      for(int i=0; i<a.length; i++)
      {
          sum+=a[i];
          
      }
      System.out.println(sum);
   }
}