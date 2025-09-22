import java.util.Scanner;
class income{
 public static void main(String[]args)
 {
 Scanner sc=new Scanner(System.in);
System.out.println("enter the percentage");
 int per=sc.nextInt();
System.out.println("enter the annual income");
 int inc=sc.nextInt();
if(per>=90 && inc<=200000)
System.out.println("eligible for scholarship");
else 
System.out.println("not eligible");
}
}