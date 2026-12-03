// 2>block Synchronizaton
class Site
{
  private boolean booked = false;
  public void doReservation()
  {
    Thread t = Thread.currentThread();
    for(int i=1; i<=10; i++)
    {
      System.out.println(t.getName()+"reservation processing")
    }
    synchronized(this)
    {
    if(!booked)
    {
      for(int i=1; i<=10; i++)
      {
        System.out.println(t.getName()+"\t reservation processing");
      }
      booked = true;
      System.out.println(t.getName()+"your ticket booked successfully");
    }else{
       System.out.println(t.getName()+"Sorry ticket not available");
     }
    }
  }
}
class User implements Runnable
{
  Site s1;
  User(Site s1){
    this.s1=s1;
  }
  public void run(){
    s1.doReservation();
  }
}
class MainClass1
{
   public static void main(String args[])
   {
      Site s1 = new Site();
      User u1 = new User(s1);
      User u2 = new User(s1);
      User u3 = new User(s1);
      User u4 = new User(s1);
      
      Thread t1 = new Thread(u1);
      Thread t2 = new Thread(u2);
      Thread t3 = new Thread(u3);
      Thread t4 = new Thread(u4);
   
      t1.setName("Manish");
      t1.setName("Manoj");
      t1.setName("Mahesh");
      t1.setName("Mohan");
      
      t1.start();
      t2.start();
      t3.start();
      t4.start();
   }
}