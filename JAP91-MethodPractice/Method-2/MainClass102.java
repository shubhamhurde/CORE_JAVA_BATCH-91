//with argument no return value
class Demo102
{
   void add(int a, int b )
   {
       System.out.println(a+b);
   }
}
class MainClass102
{
   public static void main(String[] args)
   {
       Demo102 d1 = new Demo102();
       d1.add(10, 20); //30
       d1.add(30, 40); //70
       d1.add('A', 'B');//131
       d1.add('A', 10);//75
   }
}