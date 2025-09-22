import java.util.Scanner;
class Mainarmstrong{
public static void main(String[]args){
 Scanner sc=new Scanner(System.in);
 System.out.println("enter the number n:");
int n=sc.nextInt();
int Sum=0,t=n;
while(n!=0)
{
   int d=n%10;
  Sum=Sum+d*d*d;
  n=n/10;
}
if(Sum==t)
System.out.println(t+":is a armstrong number");
else
System.out.println(t+":is not a armstrong number");
}
}
