import java.util.Scanner;
class mainhour{
public static void main(String[]args)
{
  Scanner sc=new Scanner(System.in);
  System.out.println("enter hour and minute:");
  int hr=sc.nextInt();
  int min=sc.nextInt();
  double hangle=hr*30+min*.5;
  double mangle=6*min;
  double angle=(hangle-mangle);
  if(angle<0)
  angle=angle*-1;
if (angle>180)
angle=360-angle;
 System.out.println("the least angle between "+hr+": "+min+" is:"+angle);
}
}