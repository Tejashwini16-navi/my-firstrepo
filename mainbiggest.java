import java.util.Scanner;
class mainbiggest{
public static void main(String[]args)
{
 System.out.println("enter the values:");
 Scanner bi=new Scanner(System.in);
 int a=bi.nextInt();
 int b=bi.nextInt();
 int c=bi.nextInt();
 int d=bi.nextInt();
 int big=a;
 if(b>big)
  big=b;
 if(c>big)
 big=c;
 if(d>big)
 big=d;
System.out.println("biggest is "+big);

}
}