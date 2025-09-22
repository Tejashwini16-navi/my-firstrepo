import java.util.Scanner;
class MainArmStrong1{
public static void main(String[]args){
 Scanner sc=new Scanner(System.in);
System.out.println("enter the integer n:");
 int n=sc.nextInt();
 boolean rs=isArmStrong(n);
 if(rs==true)
 System.out.println(rs+"is armstrong number");
 else
System.out.println(rs+"is not an armstrong number");
}
 static boolean isArmStrong(int x)
{
 int ct=(x+"").length();
 int Sum=0,t=x;
 	do{
	    int d=x%10;
            Sum=Sum+(int)Math.pow(d,ct);
	    x=x/10;
		}while(x!=0);
  	     
		return Sum==t;

}

}