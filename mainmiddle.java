import java.util.Scanner;
class mainmiddle{
 public static void main(String[]args)
{
Scanner sc=new Scanner(System.in);
System.out.println("enter a value");
int a=sc.nextInt();
System.out.println("enter b value");
int b=sc.nextInt();
System.out.println("enter c value");
int c=sc.nextInt();
if(a>b && a<c || a>c && a<b)
System.out.println(a+"middle value");
else if(b>a && b<c || b>c && b<a)
System.out.println(b+"middle value");
else
System.out.println(c+"middle value");
}
}

