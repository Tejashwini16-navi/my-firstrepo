import java.util.Scanner;
class MainArmStr{
public static void main(String[]args){
 Scanner sc=new Scanner(System.in);
System.out.println("enter the integer n:");
 int n=sc.nextInt();
 boolean rs=isArmStrong(n);
 if(rs==true)
 System.out.println(rs+":is armstrong number");
 else
System.out.println(rs+":is not an armstrong number");
}

static boolean isArmStrong(int x)
{
int ct=countDigits(x);
int Sum=0,t=x;
 do{	
   int d=x%10;
   Sum=Sum+getPower(d,ct);
   x=x/10;
   }while(x!=0);
 return Sum==t;
}
static int countDigits(int n)
{
 int count=0;
  do{
     count++;
     n=n/10;
}while(n!=0);
 return count;
}
 static int getPower(int n, int p)
{
 int prod=1;
  while(p>0)
    {
     prod=prod*n;
     p--;     
    }
   return prod;

}
}