//Inheritance
class calculator{
    double add(double a , double b){return a+b;}
    double sub(double a , double b){return a-b;}
    double div(double a , double b){return a/b;}
    double mul(double a , double b){return a*b;}
}
class scifiCalculator extends calculator
{
    double square(double a){return a*a;}
    double cube(double b){return b*b*b;}
}
class MainClass
{
   public static void main(String[] args)
   {
      scifiCalculator d = new scifiCalculator();
      System.out.println(d.add(10, 20));
      System.out.println(d.sub(10, 20));
      System.out.println(d.mul(10, 20));
      System.out.println(d.div(10, 20));
      System.out.println(d.square(20));
      System.out.println(d.cube(10));
   }
}