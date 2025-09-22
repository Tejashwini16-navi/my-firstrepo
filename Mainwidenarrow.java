class Mainwidenarrow
{
  static void display(double x)
{
  System.out.println("x value is:"+x);
}

 static void execute(byte num)
{
  System.out.println("num value is:"+num);
}

public static void main(String[]args)
{
  display(45.67);
  display(34.5f);
  display(5678l);
  display(45);
  short a=35;
  display(a);
  byte b=78;
  display(b);
 char c='A';
 display(c);

System.out.println("-------------------");

byte t=34;
execute(t);
short u=789;
execute((byte)u);
execute((byte)56);
execute((byte)89765l);
execute((byte)9087f);
execute((byte)90.87);

execute((byte)'a');


}

}