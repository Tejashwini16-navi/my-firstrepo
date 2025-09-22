class Rectangle{
 
 double length;
 double breadth;

void rectangleInfo()
	{
	 System.out.println("length is:"+length);
         System.out.println("breadth is:"+breadth);
	 System.out.println("area of rectangle is:"+length*breadth);
         System.out.println("perimeter of rectangle is:"+2*(length+breadth));
	}
}

class MainRectangle{
public static void main(String[]args)
{
 Rectangle r1=new Rectangle();
 r1.length=34.5;
 r1.breadth=45.6;
 Rectangle r2=new Rectangle();
 r2.length=5.5;
 r2.breadth=34.9;
r1.rectangleInfo();
System.out.println(".................,");
r2.rectangleInfo();

}
}