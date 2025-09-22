import java.util.Scanner;
class Factorial{
public static void main(String[]args){
 Scanner sc=new Scanner(System.in);
System.out.println("enter the integer n:");
 int n=sc.nextInt();
 boolean rs=isStrong(n);
 if(rs==true)
 System.out.println(rs+":is diserium number");
 else
System.out.println(rs+":is not diserium number");
}

static boolean isStrong(int x)
{
int Sum=0,t=x;
 do{	
   int d=x%10;
   Sum=Sum+fact(d);
   x=x/10;
   }while(x!=0);
 return Sum==t;
}
static int fac(int n){
 int fact=1;

 while(n>1){
 fact=fact*n; 
 n--;
}
return fact;
}
}