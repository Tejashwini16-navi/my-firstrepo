class MainRunner1
{
public static void main(String[]args)
{
 Pen p1=new Pen();
 p1.cname="Artline";
 p1.price=20.50;
 p1.color="black";

 Pen p2=new Pen();
 p2.cname="Camal";
 p2.price=25.50;
 p2.color="blue";

System.out.println("Artline info");
System.out.println(p1.cname);
System.out.println(p1.price);
System.out.println(p1.color);

System.out.println("Camal info");
System.out.println(p2.cname);
System.out.println(p2.price);
System.out.println(p2.color);
}
}
class Pen{
  String cname;
  double price;
  String color;
} 