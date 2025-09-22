class MainFactor{
public static void main(String[]args)
{
 Factorial fact=new Factorial();
  fact.number=345;
System.out.println("factorial of number:"+fact.factorialOfNumber());

}
}
 class Factorial{

 int number;

int factorialOfNumber()
{
 int fact=1 ;
 while(number>fact)
{
 
 fact=fact*number;
 number--; 
	}
return fact;

}
 

}