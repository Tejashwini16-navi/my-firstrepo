import java.util.Scanner;
class Circle2
{
 public static double areaOfCircle(int radius)
    {
 double area=3.14*radius*radius;
 return area;
  }
public static void main(String[]args)
     {
 Scanner sc=new Scanner(System.in);
 double area=0;
 for(int i=1;i<=3;i++)
 {
    System.out.println("enter the radius");
    int radius=sc.nextInt();
    area=area+areaOfCircle(radius);
 }
System.out.println("area of Circle:"+(area/3));

     }
}
