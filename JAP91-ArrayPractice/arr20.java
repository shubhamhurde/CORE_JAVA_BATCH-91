//WAP to find elemnts whos two elemts sum is equals to target without sort function
class arr20
{
     public static void main(String[] args)
     {
         int a[] = {16,34,4,18,22,20,4,44,28,13,23,27};
         int key = 50;
         
         for(int i=0; i<a.length; i++)
         {
            for(int j=i+1; j<a.length; j++)
            {
               int sum = a[i]+a[j];
               if(sum == key)
                 System.out.println(a[i]+"\t"+a[j]);
            }
         }
          
     }
}