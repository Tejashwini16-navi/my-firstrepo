import java.util.Scanner;
class main_ascend{
public static void main(String[]args)
{
 Scanner sc=new Scanner(System.in);
System.out.println("enter values");
 int a= sc.nextInt();
 int b=sc.nextInt();
 int c=sc.nextInt();
if(a<b && b>c)
 System.out.println("ascending order");
else
System.out.println("not in ascending order");
}
}
