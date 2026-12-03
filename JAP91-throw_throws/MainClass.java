//throw
class Site
{
    public void login(int age)
    {
       System.out.println("welcome to this site");
       if(age >= 70)
            homepage();
       else
            throw new ArithmeticException("age should be atlest 70 or above");

       System.out.println("thank you for visit");
    }    
    private void homepage()
    {
       System.out.println("welcome to your second home");
    }
}
class MainClass
{
    public static void main(String[] args)
    {
        System.out.println("Program Started");
        Site s = new Site();
        try{
            s.login(80);
        }catch(ArithmeticException e){
            System.out.println(e);
        };
        System.out.println("Program Ended");
    }
}