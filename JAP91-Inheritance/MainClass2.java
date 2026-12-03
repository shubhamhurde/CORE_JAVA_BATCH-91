//Hirarchical Inheritance
class Animal
{
   void eat()
   {
      System.out.println("This animal eats food");
   }
}
class Dog extends Animal
{
   void bark()
   {
     System.out.println("The dog barks");
   }
}
class Cat extends Animal
{
   void mew()
   {
     System.out.println("The cat mew");
   }
}
class MainClass2
{
   public static void main(String args[])
   {
        Dog myDog = new Dog();
        myDog.eat();
        myDog.bark();
      System.out.println("---------------------");
        Cat myCat = new Cat();
        myCat.eat();
        myCat.mew();
   }
}