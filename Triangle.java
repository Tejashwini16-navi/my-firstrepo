import java.util.Scanner;
class Triangle
{
 public static double areaOfTriangle(int base,int height)
    {
 double area=0.5*base*height;
 return area;
  }
public static void main(String[]args)
     {
 Scanner sc=new Scanner(System.in);
 double area=0;
 for(int i=1;i<=3;i++)
 {
    System.out.println("enter the height and base");
    int height=sc.nextInt();
    int base=sc.nextInt();
    area=area+areaOfTriangle(base,height);
 }
System.out.println("area of triangle:"+(area/3));

     }
}
