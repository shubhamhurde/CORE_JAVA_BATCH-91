//INTERFACE Problem-1 IN JAVA
interface IndianMother
{
    default void food()
    {
        System.out.println("Chapati Ready");
    }
}
interface BritishMother 
{
    default void food()
    {
        System.out.println("Pasta Ready");
    }
}
class Son implements IndianMother,BritishMother
{
     public void food()
     {
        IndianMother.super.food();
        BritishMother.super.food();
     }
}
class MainClass
{
    public static void main(String[] args)
    {
         Son s = new Son();
         s.food();
    }
}