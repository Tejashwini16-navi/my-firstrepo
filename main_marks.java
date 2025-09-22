import java.util.Scanner;
class main_marks{
 public static void main(String[]args)
 {
 Scanner sc=new Scanner(System.in);
System.out.println("enter marks of p");
 int p=sc.nextInt();
System.out.println("enter marks of c");
 int c=sc.nextInt();
System.out.println("enter marks of m");
 int m=sc.nextInt();
System.out.println("enter marks of b");
 int b=sc.nextInt(); 
if(p<35 || c<35 || m<35 || b<35)
System.out.println("fail");
else{
 double per=(p+c+m+b)/4.0;
if (per>=85)
System.out.println("distinction");
else if(per>=60)
System.out.println("first class");
else if(per>=50)
System.out.println("second class");
else
System.out.println("pass");
}
}
}
