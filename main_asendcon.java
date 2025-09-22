import java.util.Scanner;
class main_asendcon{
public static void main(String []args)
{
Scanner sc=new Scanner(System.in);
System.out.println("enter value a");
 int a=sc.nextInt();
System.out.println("enter value b");
int b=sc.nextInt();
  System.out.println("enter value c");
int c=sc.nextInt();


int max=(a>b && a>c)?a:(b>c)?b:c;
int min=(a<b && a<c)?a:(b<c)?b:c;
int mid=(a+b+c)-(max+min);
System.out.println("ascend:" +min+ "," +mid+ "," +max);
System.out.println("descend:" +max+ "," +mid+ "," +min);
}
}