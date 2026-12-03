//multilevel inheritance
class ElectronicDevice
{
   void powerOn()
   {
      System.out.println("Device is turning on...");
   }
}
class MobilePhone extends ElectronicDevice
{
   void makeCall()
   {
     System.out.println("Maling a phone call...");
   }
}
class SmartPhone extends MobilePhone
{
    void useApps()
    {
       System.out.println("Opening docial media apps...");
    }
}
class MainClass1
{
    public static void main(String[] args)
    {
       SmartPhone myPhone = new SmartPhone();
       myPhone.powerOn();
       myPhone.makeCall();
       myPhone.useApps();
    }    
}
