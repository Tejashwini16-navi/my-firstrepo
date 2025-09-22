class Circle
{
final static double PI=3.143;
        double radius;
     
    Circle(double radius)
{
   this.radius=radius; //differentiate with "this" keyword to global variable

}
  void circleInfo()
{
 System.out.println("radius is:"+radius);
System.out.println("area is:"+PI*radius*radius);
System.out.println("circum is:"+2*PI*radius);
}

}
class MainCircle_con{
 public static void main(String[]args)
{
 Circle c1=new Circle(7.8);
 Circle c2=new Circle (3.8);
c1.circleInfo();
System.out.println("---------------");
c2.circleInfo();


}

}