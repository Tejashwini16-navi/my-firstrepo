import java.util.Scanner;
class mainsmally{
public static void main(String[]args)
 {
 Scanner sc=new Scanner(System.in);
 System.out.println("enter value:");
 int a=sc.nextInt();
 int b=sc.nextInt();
 int small= a ;
 if (b<small)
System.out.println(" not small"+small);
else
System.out.println(" is small"+small);
}
}