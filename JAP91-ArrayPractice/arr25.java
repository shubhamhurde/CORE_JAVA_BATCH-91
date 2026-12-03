//Binary search algorithm 
class arr25
{
    public static void main(String[] args)
    {
       int a[] = {1,4,6,8,10,11,12,14,16,20,24,26,27,30,31,34};
       //indx     0 1 2 3  4  5  6  7  8  9 10 11 12 13 14 15 
         //start                       -
         //end                                              -
       int key = 27;
       int index = binarySearch(a, key, 0, a.length-1);
       System.out.println(index);
    }
    private static int binarySearch(int a[], int key, int start, int end)
    {
     
       if(start<=end)
       {
          int mid = start + (end - start)/2; //12
          if(a[mid]>key)
                return binarySearch(a, key, start, mid-1);
          else if(a[mid]<key)
                return binarySearch(a, key, mid+1, end);
          else 
              return mid;
       }
       return -1;
    }
}