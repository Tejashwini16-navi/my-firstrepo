import java.util.Scanner;
class MainB{
 public static void main(String[]args)
{
 Scanner sc=new Scanner(System.in);
 System.out.println("enter the value");
 int a=sc.nextInt();
 int b=sc.nextInt();
 int c=sc.nextInt();
 int d=sc.nextInt();
 int big=a;
 if (b>big)
 big=b;
if(c>big)
big=c;
else
big=d;
System.out.println(big+ " is bigger");
}
}
