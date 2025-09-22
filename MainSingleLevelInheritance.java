class Fruit
{
  Fruit()
  {
 System.out.println("Fruit constructor");
}
}

class Apple extends Fruit
{
  Apple()
  {
 System.out.println("Apple constructor");
   }
}

x
class MainSingleLevelInheritance
{
 public static void main(String[]args)
{
 Fruit f1=new Fruit();
 System.out.println("-----------------");
 Apple a1=new Apple();
 
}


}