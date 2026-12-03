//Interface Problem-2 in java
interface Car
{
  int maxSpeed = 120;
  void color();
  void type();
  void cc();
}
class HondaCar implements Car
{
  int minSpeed = 40;
  public void color()
  {
    System.out.println("Honda available in all color");
  }
  public void type()
  {
    System.out.println("Honda available in all segment");
  }
  public void cc()
  {
    System.out.println("HondaCar available in 1000cc to 3000cc");
    System.out.println("minSpeed = "+minSpeed+"maxSpeed = "+maxSpeed);
  }
}
class BMWCar implements Car
{
  int minSpeed = 60;
  public void color()
  {
    System.out.println("BMWCar available in white, black, grey, blue color");
  }
  public void type()
  {
    System.out.println("BMWCar available in SEDAN amd SUV");
  }
  public void cc()
  {
    System.out.println("BMWCar available in 2000cc to 4000cc");
    System.out.println("minSpeed = "+minSpeed+"maxSpeed = "+maxSpeed);
  }
}
class FerrariCar implements Car
{
   int minSpeed = 80;
   public void color()
  {
    System.out.println("FerrariCar  available in red, yellow, orange color");
  }
  public void type()
  {
    System.out.println("Ferrari available in sport segment");
  }
  public void cc()
  {
    System.out.println("FerrariCar available in 4000cc to 7000cc");
    System.out.println("minSpeed = "+minSpeed+"maxSpeed = "+maxSpeed);
  }
}
class MainClass1
{
   public static void main(String args[])
   {
      Car c = new FerrariCar();
      c.color();
      c.type();
      c.cc();
   }
}
