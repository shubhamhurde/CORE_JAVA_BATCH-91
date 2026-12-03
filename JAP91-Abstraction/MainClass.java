//Abstraction
abstract class Payment	
{
   abstract void pay(double amount);
 
   void showMessage()
   {
      System.out.println("Payment processing...");
   }
}
class UPIPayment extends Payment {

    @Override
    void pay(double amount)
    {
        System.out.println("Paid Rs. " + amount + " using UPI");
    }
}
class CARDPayment extends Payment
{
    @Override
    void pay(double amount)
    {
        System.out.println("Paid RS. "+ amount + " using Card");
    }
   
}
class NETBanking extends Payment
{
    @Override
    void pay(double amount)
    {
        System.out.println("Paid RS. "+ amount + " using banking");
    }
   
}
class CHEQUEPayment extends Payment
{
    @Override
    void pay(double amount)
    {
        System.out.println("Paid RS. "+ amount + " using cheque");
    }
   
}
class MainClass {

    public static void main(String[] args) {

        Payment p;

        p= new UPIPayment();
        p.showMessage();
        p.pay(2000);
        
        p = new CARDPayment();
        p.showMessage();
        p.pay(4000);

        p = new NETBanking();
        p.showMessage();
        p.pay(6000);
 
        p = new CHEQUEPayment();
        p.showMessage();
        p.pay(8000);
 
    }
}