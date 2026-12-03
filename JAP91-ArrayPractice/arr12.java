import java.util.Arrays;
class arr12
{
   //To shift first element to the last without using third variable and loop
   public static void main(String[] args)
   {
      int a[] = {10,20,30,40,50,60,70,80,90,100};
      
      a[0] = a[0]+a[a.length-1];
      a[a.length-1] = a[0]-a[a.length-1];
      a[0] = a[0] - a[a.length-1];
  
      System.out.println(Arrays.toString(a));
   }
}