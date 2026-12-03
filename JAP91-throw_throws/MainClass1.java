//throws
class Site
{
    public void login(int age) throws ClassNotFoundException, InstantiationException, IllegalAccessException {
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
class MainClass1
{
    public static void main(String[] args)
    {
        System.out.println("Program Started");
        Site s = new Site();
        try{
            s.login(28);
        }catch(ArithmeticException| ClassNotFoundException| InstantiationException| IllegalAccessException e){
            System.out.println(e);
        };
        System.out.println("Program Ended");
    }
}