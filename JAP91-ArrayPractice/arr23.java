//linea Search algorithm
class arr23
{
     public static void main(String[] args)
     {
          int a[] = {1,6,3,9,12,13,14,4,2,16};
          int key = 13;
          int index = linearSearch(a, key);
          System.out.println(index); 
     }
     private static int linearSearch(int a[], int key)
     {
         for(int i=0; i<a.length; i++)
         
               if(a[i]==key)
                   return i;
               return -1;
     }
}