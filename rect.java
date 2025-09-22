import java.util.Scanner;
class rect{
public static void main(String[]args)
{
 System.out.println("enter the length and breadth");
 Scanner re=new Scanner(System.in);
 double length=re.nextDouble();
 double breadth=re.nextDouble();
 double perimeter=2*(length+breadth);
 double area=length*breadth;
 System.out.println("lenght and breadth is:"+length+" "+breadth);
 System.out.println("perimeter is:"+perimeter);
 System.out.println("area is:"+area);
}
}