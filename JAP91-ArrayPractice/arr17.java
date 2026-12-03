 /*
-Consider black number which is divisible by 4
-consider a white number which is divisible by 6
-consider gray number which is divisible by both white and bkack

-replace black number with -1
-replace white number with -2
-replace gray number with -3
*/

import java.util.Arrays;
class arr17
{
    public static void main(String[] args)
    {
        int a[]= {12,14,15,10,11,18,22,24,29,13,8,3,26};
        for(int i=0; i<a.length; i++)
        {
           a[i]=(a[i]%4==0)?(a[i]%6==0)?-3:-1:(a[i]%6==0)?-2:a[i];
        }
       System.out.println(Arrays.toString(a));
    }
}