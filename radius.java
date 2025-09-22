import java.util.Scanner;
class radius{
public static void main(String[]args)
{
 System.out.println("enter the radius:");
 Scanner Kb=new Scanner(System.in);
 double radius=Kb.nextDouble();
 double area=3.143*radius*radius;
 double cir=2*3.143*radius;
 System.out.println("radius is:"+radius);
}
}