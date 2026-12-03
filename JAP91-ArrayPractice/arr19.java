//WAP to find elemnts whos two elemts sum is equals to target 
import java.util.Arrays;
class arr19
{
     public static void main(String[] args)
     {
         int a[] = {16,34,4,18,22,20,4,44,28,13,23,27};
         Arrays.sort(a);
         int key = 50;
         int start = 0, end = a.length-1;
          while(start<end)
          {
             int sum = a[start] + a[end];
             if(sum == key)
             {
                System.out.println(a[start]+"\t"+a[end]);
                start++;
                end--;
             }
             else if(sum>key)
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