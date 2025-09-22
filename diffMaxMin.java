import java.util.Scanner;
class diffMaxMin{
public static void main(String[]args)
{
 Scanner sc=new Scanner(System.in);
System.out.println("enter the integer n:");
 int n=sc.nextInt();
 int sr=diffMaxMin(n);
 System.out.println(sr+":difference is");
}
  
static int diffMaxMin(int x)
{
 int max=-9,min=9;
  do{
    int d=x%10;
    if(d>max)
    max=d;
    
    if(d<min)
    min=d;
    x=x/10;
    }while(x!=0);

  return max-min;
}
}