import java.util.Scanner;
class mainbiggerone{
public static void main(String[]args)
 {
 Scanner sc=new Scanner(System.in);
 System.out.println("enter a value:");
 int a=sc.nextInt();
 System.out.println("enter b value:");
 int b=sc.nextInt();
 System.out.println("enter c value:");
 int c=sc.nextInt();
 System.out.println("enter d value:");
 int d=sc.nextInt();
 int big=a;

 if(b>big)
 big=b;
 if(c>big)
 big=c;
 else
 big=d;
 System.out.println(big+"is bigger");
}
}