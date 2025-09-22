import java.util.Scanner;
class main_intdistinct{
 public static void main(String[]args)
{
 Scanner sc=new Scanner(System.in);
 System.out.println("enter values:");
 int a=sc.nextInt();
 int b=sc.nextInt();
 int c=sc.nextInt();
 if(a!=b && b!=c && c!=a)
 System.out.println(" all are distinct");
else
System.out.println(" all are not distinct");
}
}