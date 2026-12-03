//Default constructor 
class Demo2
{
    int a, b;
    Demo2()
    {
       a = 20;
       b = 30;
       System.out.println("default constructor called ");
    }
    void display()
    {
       System.out.println("a="+a+"b="+b);
     }
}
class MainClass2
{
    public static void main(String args[])
    {
       Demo2 d1 = new Demo2();
       Demo2 d2 = new Demo2();
       Demo2 d3 = new Demo2();
       d1.display();
       d2.display();
       d3.display();
    }
}