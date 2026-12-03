class arr7
{
    public static void main(String[] args)
    {
         int a[] = {1,2,3,4,5};    
         int max = 0;            
         int sMax = 0;
    
         for(int i=0; i<a.length; i++) 
         {
             if(max<a[i])
             {   
                 sMax = max;
                 max = a[i];
             }
             else if(sMax<a[i] && a[i]!=max)
                 sMax = a[i];
         }
         System.out.println(max);
         System.out.println(sMax);
    }
}