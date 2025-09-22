import java.util.Scanner;
class main_equcon{
public static void main(String[]args)
{
 Scanner sc=new Scanner(System.in);
 System.out.println("enter the value of a");
 int a=sc.nextInt();
 System.out.println("enter the value of b");
 int b=sc.nextInt();
 String rs=(a==b)?"equal":"not equal";
System.out.println("numbers are "+rs);
}
}