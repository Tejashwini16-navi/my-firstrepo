class Circle{
final static float pi=3.143f;
 double radius;
  
Circle(double rad)
  {
 radius=rad;
      }

void displayInfo()
{

System.out.println("radius is:"+radius);
System.out.println("area is :"+pi*radius*radius);
System.out.println("circumference is:"+2*pi*radius);
}
}
class MainCir_Cons{
public static void main(String[]args)
{
 Circle c1=new Circle(3.14);
 Circle c2=new Circle(5.67);

c1.displayInfo();
System.out.println("----------------");
c2.displayInfo();

}
}