//Encapsulation

class BankAccount
{
   private double balance ;    

   public double getBalance()
   {
      return balance;
   }
   
   public void setBalance(double balance)
   {
      this.balance = balance;
   }

   public void deposit(double amount)
   {
       if(amount>0)
       {
          balance = balance + amount;
          System.out.println("amount depsit");
       }
       else
          System.out.println("Invalid Balance");
   }
   public void withdraw(double amount)
   {
       if(amount > 0 && amount <= balance)
       {
          balance = balance - amount;
          System.out.println("withdraw successfully");
       }
       else
         System.out.println("Insufficient balance or invalid amount");
   }  
}
class MainClass
{
    public static void main(String args[])
    {
       BankAccount account = new BankAccount();

       account.setBalance(10000);
       System.out.println("Available Balance is Rs: "+account.getBalance());

       account.deposit(2000);
       System.out.println("Available Balance is RS: "+account.getBalance());

       account.withdraw(3000);
       System.out.println("Available Balance is Rs: "+account.getBalance());
    }
    
}
