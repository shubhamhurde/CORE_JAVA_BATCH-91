//Marker Interface
interface MyMarker
{

}
class PremiumCustomer implements MyMarker
{
     String name = "Dilraj";
}
class NormalCustomer
{
    String name = "Amit";
}
class MainClass
{
    public static void main(String args[])
    {
       PremiumCustomer p = new PremiumCustomer();
       NormalCustomer n = new NormalCustomer();
       
       if(p instanceof  MyMarker)
       {
           System.out.println("Premium Customer: 20% Descount");
       }

       if(n instanceof  MyMarker)
       {
           System.out.println("Premium Customer: 20% Descount");
       }
       else
       {
          System.out.println("Normal Customer: No Special Descount");
       }
    }
}