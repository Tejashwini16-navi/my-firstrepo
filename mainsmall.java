import java.util.Scanner;
class mainsmall{
public static void main(String[]args)
{
 System.out.println("enter the values:");
 Scanner sm=new Scanner(System.in);
 int a=sm.nextInt();
 int b=sm.nextInt();
 int small=a;
 if(b<small)
 small=b; 
System.out.println("smallest is "+small);
}
}