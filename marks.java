import java.util.Scanner;
class marks{
 public static void main(String[]args)
 {
 Scanner sc=new Scanner(System.in);
System.out.println("enter the marks");
 int p=sc.nextInt();
 int c=sc.nextInt();
 int m=sc.nextInt();
 int b=sc.nextInt();
 if(p>=80 && c>=80 && m>=80 && b>=80)
System.out.println("distinction");
else if(p>=70 && p<80 && c>=70 && c<80 && m>=70 && m<80 && b>=70 && b<80)
System.out.println("first class");
else if (p>=60 && p<70 && c>=60 && c<70 && m>=60 && m<70 && b>=60 && b<70)
System.out.println("second class");
else if (p>=35 && p<60 && c>=35 && c<60 && m>=35 && m<60 && b>=35 && b<60)
System.out.println("pass");
else
System.out.println("fail");
}
}