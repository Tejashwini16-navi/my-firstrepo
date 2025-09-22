class Room
{
  Room()
  {
   System.out.println(" Room is created");
  }

}
class House
{
 Room r;
   House()
   {
   r=new Room();//Composition
   System.out.println("House is constructed");
    }

}
class MainCompoHouse
{
  public static void main(String[]args)
  {
   House h1=new House();
   House h2=new House();
   House h3=new House();

}
}





