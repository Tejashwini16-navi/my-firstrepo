import java.util.Scanner;
class date{
 public static void main(String[]args)
 {
 Scanner sc=new Scanner(System.in);
System.out.println("enter the day");
 int d=sc.nextInt();
System.out.println("enter the month");
 int m=sc.nextInt();
System.out.println("enter the year");
 int y=sc.nextInt();
if(d>=1 && d<=31 && m>=1 && m<=12 && y>=1000)
System.out.println("date is valid:" +d+ "-" +m+ "-" +y);
else
System.out.println("invalid");
}
}
