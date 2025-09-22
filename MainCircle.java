class Circle{
  double radius;
	void circleInfo()
          {
         System.out.println("radius is:"+radius);
         System.out.println("area is:"+3.14*radius*radius);
         System.out.println("circumference is:"+2*3.14*radius);   
                  }
}
class MainCircle{
public static void main(String[]args){
 Circle c1=new Circle();
 c1.radius=45.67;
 Circle c2=new Circle();
 c2.radius=50.67;
c1.circleInfo();
System.out.println(".......................");
c2.circleInfo();

}

}