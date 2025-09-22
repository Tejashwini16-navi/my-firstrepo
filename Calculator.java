class Calculator
{
  public static void main(String[]args)
{
   addition(1,3);
   substraction(5,4);
   multiplication(10,45);
   division(20,5);	
}
public static void addition(int a,int b)
{
   int add=a+b;
  System.out.println("Addition of "+a+" and "+b+" is :" +add);

}
public static void substraction(int c,int d)
{
  int sub=c-d;
 System.out.println("Substraction of "+c+" and "+d+" is:" +sub);
}
 public static void multiplication(int j,int k)
{
  int mul=j*k;
 System.out.println("Multiplication of "+j+" and "+k+" is:" +mul);
}
 public static void division(int p,int q)
{
  int div=p/q;
 System.out.println("Division of "+p+" and "+q+" is:" +div);
}


}