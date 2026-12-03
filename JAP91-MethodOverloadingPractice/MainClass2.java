//3. Method Auto-Promotion
//Now suppose you have only this method:

class Demo2
{
   void show(double a)
   {
      System.out.println("double method");
   }
}
class MainClass2
{
   public static void main(String[] args)
   {
     Demo2 d = new Demo2();
     d.show(10);
   }
}
//Java says: "I don't have show(int), but int can be promoted to double."
/*4. Why do we need auto-promotion?

Suppose you want to accept byte, short, int, long, etc.
Without auto-promotion, you might think you need:

void show(byte x)
void show(short x)
void show(int x)
void show(long x)
void show(float x)
void show(double x)

But you don't necessarily need all of them.
You can have:
void show(double x)
and smaller compatible primitive types can be promoted to double.

For example:

d.show(10);       // int → double
d.show(10L);      // long → double
d.show(10.5f);    // float → double
*/