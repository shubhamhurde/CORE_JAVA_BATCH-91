//Multi Threading by using thread class :-1
class Listening extends Thread
{
   public void musicListening()
   {
      for(int i=1; i<=10; i++)
      {
        System.out.println("Music Listening");
      }
   }   
   public void run()
   {
      musicListening();
   }
}
class Reading extends Thread
{
   public void bookReading()
   {
      for(int i=1; i<=10; i++)
      {
        System.out.println("Book Reading Process");
      }
   }   
   public void run()
   {
      bookReading();
   }
}
class Writing extends Thread
{
   public void  bookWriting()
   {
      for(int i=1; i<=10; i++)
      {
        System.out.println("book writing processing");
      }
   }   
   public void run()
   {
      bookWriting();
   }
}
class MainClass
{
   public static void main(String[] args)
   {
     Writing w = new Writing();
     Reading r = new Reading();
     Listening l = new Listening();
     w.start();
     r.start();
     l.start();
   }
}