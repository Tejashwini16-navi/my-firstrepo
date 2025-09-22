import java.util.Scanner; 
class MainLabel{
public static void main(String[]args)
{
  Scanner scan=new Scanner(System.in);
  System.out.println("enter the number n:");
  int n =scan.nextInt();
  teju:
  for(int i=1;i<=3;i++)
  {
    rush:
       for(int j=1;j<=3;j++)
	{ 
	  if(i==2){break teju;}
	 System.out.println(i+" "+j);
        }
}
}
}

