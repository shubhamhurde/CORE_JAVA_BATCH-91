7. Why return type cannot overload a method

This is not allowed:

class Demo
{
   int show(int x)
   {
      return x;
   }

   double show(int x)
   {
      return x;
   }
}

Why?
Both methods have exactly the same parameter list:

show(int)
show(int)

Only the return type is different.
Java does not consider return type while selecting an overloaded method
So this is allowed:

show(int)
show(double)
But this is not:
int show(int)
double show(int)
Easy rule to remember

Method overloading = same method name + different parameter list.
Return type alone cannot create method overloading.