 /*
-Consider black number which is divisible by 4
-consider a white number which is contains 4
-consider gray number which is both white and black

-replace black number with -1
-replace white number with -2
-replace gray number with -3
*/
import java.util.Arrays;
class arr18
{
     public static void main(String[] args)
     {
          int a[]= {16,34,41,18,22,28,4,44,32,13,23,27};
        
          for(int i=0; i<a.length; i++)
          {
             if(checkContains(a[i]))
                if(a[i]%4==0)
                    a[i] = -3;
                else
                    a[i] = -2;
             else
                if(a[i]%4==0)
                    a[i] = -1;
          }
          System.out.println(Arrays.toString(a));
     }
     private static boolean checkContains(int n)
     {
        while(n!=0)
        {
           if(n%10 == 4)
                 return true;
           n/=10;
        }
        return false;
     }
 
}