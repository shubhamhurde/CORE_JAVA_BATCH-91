//this keyword practical ipmlimantation
class Student
{
  int age;
  String name;
  
  Student(int age, String name)     //agar ya int x, String y hota 
  {
      this.age = age;              //age = x; no need of this keyeword / agar sirf age = age likhenge to ye 0 value return karega
      name = name;                 //name = y; no need of this keyword / agar sif age = age likhenge to ye null value return karega
  }

  void display()
  {
     System.out.println("Age:  "+this.age);
     System.out.println("Name:  "+this.name);
  }
}
class MainClass
{
    public static void main(String[] args)
    {
        Student s1 = new Student(21, "Shubham");
        Student s2 = new Student(22, "Rahul");

        s1.display();
        s2.display();
    }
}