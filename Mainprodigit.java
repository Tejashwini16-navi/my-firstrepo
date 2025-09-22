import java.util.Scanner;
class Mainprodigit{
public static void main(String[]args){
 Scanner sc=new Scanner(System.in);
 System.out.println("enter the number n:");
int n=sc.nextInt();
 int epro=1,opro=1;
 while(n!=0)
{
int d=n%10;
 if(n%2==0)
  epro=epro*d;
else
opro=opro*d;
  n=n/10;
}
 System.out.println("pro of even digit is:"+epro);
System.out.println("pro of odd digit id:"+opro);
}
}
