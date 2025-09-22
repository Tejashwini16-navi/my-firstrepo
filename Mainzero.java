import java.util.Scanner;
class Mainzero{
public static void main(String[]args)
{
 System.out.println("enter perimeter:");
 Scanner sc=new Scanner(System.in);
 int n=sc.nextInt();
 String st="zero";
 if(n!=0)
 st="non-zero";
 System.out.println(n+" is a "+st);
}
}
