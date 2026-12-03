//Binary search algorithm 
class arr24
{
    public static void main(String[] args)
    {
       int a[] = {1,4,6,8,10,11,12,14,16,20,24,26,27,30,31,34};
       //indx     0 1 2 3  4  5  6  7  8  9 10 11 12 13 14 15 
         //start                 -
         //end                   -
       int key = 12;
       int index = binarySearch(a, key);
       System.out.println(index);
    }
    private static int binarySearch(int a[], int key)
    {
       int start =0; //6
       int end = a.length-1; //6
       while(start<=end)
       {
          int mid = start + (end - start)/2; //5
          if(a[mid]>key)
                end = mid-1;
          else if(a[mid]<key)
                start = mid+1;
          else 
              return mid;
       }
       return -1;
    }
}