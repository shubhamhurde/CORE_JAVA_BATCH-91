import java.util.Arrays;
class arr13
{
   //WAP to shift last variable to first without using third variable
   public static void main(String[] args)
   {
       int a[] = {10,20,30,40,50,60,70,80,90,100};
       
       for(int i=a.length-2; i>=0; i--)
       {
           a[i] = a[i] + a[i+1];
           a[i+1] = a[i] - a[i+1];
           a[i] = a[i] - a[i+1];
       }
       System.out.println(Arrays.toString(a));
   }
} 