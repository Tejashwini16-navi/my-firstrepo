import java.util.Scanner;
class Mainbig{
public static void main(String[]args)
{
  System.out.println("enter the biggest value:");
  Scanner sc=new Scanner(System.in);
  int a= sc.nextInt();
  int b=sc.nextInt();
  int big=a;
  if(b>big)
   big=b;
System.out.println("Bigger value is:"+big);

}
}