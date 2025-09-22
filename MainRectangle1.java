class Rectangle{
 double length;
 double breadth;

     Rectangle(double len,double brd)
      {
         length=len;
         breadth=brd;
        }
void rectangleInfo()
{
 System.out.println("length is :"+length);
System.out.println("breadth is :"+breadth);
System.out.println("area is :"+length*breadth);
System.out.println("perimeter is :"+2*(length+breadth));
}
}

class MainRectangle1
{
 public static void main(String[]args)
{
 Rectangle r1=new Rectangle(7.8,8.78);
 Rectangle r2=new Rectangle(10.5,11.2);

r1.rectangleInfo();
System.out.println("------------------");
r2.rectangleInfo();
}
}






