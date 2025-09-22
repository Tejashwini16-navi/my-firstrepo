import java.util.Scanner;
class mainbiggy{
public static void main(String[]args)
 {
 Scanner sc=new Scanner(System.in);
 System.out.println("enter value:");
 int a=sc.nextInt();
 int b=sc.nextInt();
 int c=sc.nextInt();
 int d=sc.nextInt();
 int biggest;
   if (a >= b && a >= c && a >= d) 
    biggest = a;
   else if (b >= a && b >= c && b >= d) 
     biggest = b;
   else if (c >= a && c >= b && c >= d) 
    biggest = c;
    else 
    biggest = d;
  System.out.println(biggest + " is the biggest");
}
}