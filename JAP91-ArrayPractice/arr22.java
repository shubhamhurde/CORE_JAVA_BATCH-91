//WAP to find elements whos three elemts sum is equals to target 
import java.util.Arrays;
class arr22
{
     public static void main(String[] args)
     {
         int a[] = {16,34,18,22,20,4,44,28,30,13,23,27};
         Arrays.sort(a);
         int key = 50;
      
        for(int i=0; i<a.length-2; i++)
       {
          int start = i + 1;
          int end = a.length - 1;

          while(start < end)
          {
             int sum = a[i] + a[start] + a[end];

             if(sum == key)
             {
                System.out.println(a[i] + "\t" + a[start] + "\t" + a[end]);
                start++;
                end--;
             }
             else if(sum > key)
             {
               end--;
             }
             else
             {
              start++;
             }
        }
     }
   }
}
