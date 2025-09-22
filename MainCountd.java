import java.util.Scanner;
class Maincountd{
public static void main(String[]args){
 Scanner sc=new Scanner(System.in);
 System.out.println("enter the number n:");
int n=sc.nextInt();
 int Sum=0,count=0;
do{
   int d=n%10;
  Sum=Sum+d;
   count++;
 n=n/10;
}while(n!=0);
System.out.println("average of digits:"+Sum/count);
}
}
