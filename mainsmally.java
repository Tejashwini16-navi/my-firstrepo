import java.util.Scanner;
class mainsmally{
public static void main(String[]args)
 {
 Scanner sc=new Scanner(System.in);
 System.out.println("enter value:");
 int a=sc.nextInt();
 int b=sc.nextInt();
 if (a<b)
System.out.println( a+"is smaller");
else if(b<a)
System.out.println(b+ "is smaller");
else
System.out.println("both are equal");
}
}