import java.util.Arrays;
class arr11
{
  //WAP to shift first element to last without using third element
  public static void main(String[] args)
  {
     int a[] = {10,20,30,40,50,60,70,80,90,100};
      
     for(int i=0; i<a.length-1; i++)
     {
        a[i] = a[i]+a[i+1];
        a[i+1] = a[i]-a[i+1];
        a[i] = a[i]-a[i+1];
     }
     System.out.println(Arrays.toString(a));
  }
}