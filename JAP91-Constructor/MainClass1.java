class Student
{
   int id;              // instance variable
   String name;         // instance variable

   static String college = "TGPCET";  // static variable

   Student(int i, String n)
   {
      id = i;
      name = n;

      college = "TGPCET Nagpur";
   }
}

class MainClass1
{
   public static void main(String[] args)
   {
      Student s1 = new Student(101, "Shubham");
      Student s2 = new Student(102, "Harshal");

      System.out.println(s1.id);
      System.out.println(s1.name);
      System.out.println(Student.college);           

      System.out.println(s2.id);
      System.out.println(s2.name);
      System.out.println(Student.college);

   }
}