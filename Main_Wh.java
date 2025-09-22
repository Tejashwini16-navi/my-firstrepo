import java.util.Scanner;
class Main_Wh
{
public static void main(String[]args)
{
Scanner sc=new Scanner(System.in);
 System.out.print("Enter the value: ");
 int n = sc.nextInt();
int i=1;
while(i<=n)
{
 if(n%2==0)
 System.out.println("hii") ;
 else
System.out.println("bye");
i++;
}
}
}