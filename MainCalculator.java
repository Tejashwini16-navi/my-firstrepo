class Calculator
{
 int v1;
 int v2;
   Calculator(int v1,int v2)
{
 this.v1=v1;
 this.v2=v2;
}
int add()
{
 int sum=v1+v2;
 return sum;
}
int sub()
{
 int difference=v1-v2;
 return difference;
}
int multi()
{
  int product=v1*v2;
 return product;
}
int div()
{
 int quotient=v1/v2;
return quotient;
}
int remain()
{
  int remainder=v1%v2;
 return remainder;
}

}
 
class MainCalculator
{
 public static void main(String[]args)
{
 
 Calculator c1=new Calculator(5,10);

 System.out.println("addition is:"+c1.add());
 System.out.println("substraction is:"+c1.sub());
 System.out.println("multiplication is:"+c1.multi());
 System.out.println("division is:"+c1.div());
 System.out.println("remainder is:"+c1.remain());

}


}






