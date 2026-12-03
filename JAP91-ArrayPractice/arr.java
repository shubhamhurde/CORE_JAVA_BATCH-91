public class arr
{
   //Wap to create an array, to store elements into it and display all elements
    public static void main(String[] args)
    {
        int a[] = new int[5];
        a[3]=30;
        a[1]=40;
        a[0]=50;
        for(int i=0; i<a.length; i++)
        {
          System.out.print(a[i]+" ");
        }
    }
}