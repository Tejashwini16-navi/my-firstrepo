class Square
{
 double side;
  
   Square(double si)
 {
    side=si;
   }

 void squareInfo()
   {
    System.out.println("side is:"+side);
    System.out.println("area is:"+side*side);
    System.out.println("perimeter is:"+4*side);
   }
}
class MainSquare1
{
public static void main(String[]args)
{
 Square s1=new Square(45.6);
 Square s2=new Square(89.67);

s1.squareInfo();
System.out.println("----------------");
s2.squareInfo();

}

}





