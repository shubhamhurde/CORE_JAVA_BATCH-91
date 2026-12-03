class arr5
{
     //WAP to display grater elements than average of array
     public static void main(String[] args)
     {
        int a[] = {1,2,3,4,5,6,7,8,9,10,11};
        int sum = 0;

        for(int i=0; i<a.length; i++)
          sum+=a[i];  

        double avg = sum/(double)a.length;

        for(int i=0; i<=a.length; i++)
          if(i>avg)
            System.out.print(i+" ");
        
     }
}5 