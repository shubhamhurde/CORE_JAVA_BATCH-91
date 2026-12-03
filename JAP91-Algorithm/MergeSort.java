import java.util.Arrays;
class MergeSort
{
     public static void main(String[] args)
     {
         int a[] = {38, 27, 43, 3, 9, 82, 10};
         divide(a, 0, a.length-1);
         System.out.println(Arrays.toString(a));
     }
     private static void divide(int a[], int low, int high)
     {
      //Base condition
        if(low >= high)
        {
           return;
        }
        
        int mid = (low + high)/2;
        
        //divide left part
        divide(a, low, mid);

        //divide right part
        divide(a, mid+1, high);
       
        //merge both parts
        merge(a, low, mid, high);
     }
     private static void merge(int a[], int low, int mid, int high)
     {
       int temp[] = new int[high-low+1];
       int i = low;
       int j = mid+1;
       int k = 0;
         
        //compare both parts
       while(i <= mid && j <= high)
       {
        if(a[i]<a[j])
        {
           temp[k]=a[i];
           i++;
           k++;
        }
        else
        {
           temp[k]=a[j];
           j++;;
           k++;
        }
      }

       //remaining left elements
        while(i <= mid)
        {
           temp[k]=a[i];
           i++;
           k++;
        }
       //remaining right elements
       while(j <= high)
       {
          temp[k]=a[j];
          j++;
          k++;
       }

       //copy temp into original array
       for(int x=0; x<temp.length; x++)
       {
          a[low + x] = temp[x];
       }
     }
}