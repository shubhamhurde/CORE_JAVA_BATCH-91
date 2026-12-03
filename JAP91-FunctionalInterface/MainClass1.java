  //Functional Interface 1

@FunctionalInterface
interface MyInterface {
    void show();
}

class MainCLass1 
{
    public static void main(String[] args) 
    {
        MyInterface obj1 = () -> {
            System.out.println("Hello Java");
        };

        MyInterface obj2 = () -> {
          for(int i=1; i<=10; i++)
          {
             for(int j=i; j>=1; j--)
             {
                System.out.print("*");
             }
             System.out.println();
          }
       };

        obj1.show();
        obj2.show();
    }
}