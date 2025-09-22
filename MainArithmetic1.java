class MainArithmetic1
{
public static void main(String[]args)
{

 Operation op=new Operation();
  op.number=7825;

System.out.println("count of digits:"+op.countDigits());
System.out.println("sum of digits:"+op.sumOfDigits());
System.out.println("biggest of digits:"+op.getBigDigits());
System.out.println("smallest of digits:"+op.getSmallDigits());
System.out.println("average of digits:"+op.averageDigits());
}
}

class Operation
{
 int number;

int countDigits()
{
 int count=0,temp=number;
    do{
     count++;
     temp=temp/10;
      }while(temp!=0);
return count;
}

int sumOfDigits()
{
  int sum=0, temp=number;
  	do{
	sum=sum+temp%10;
	temp=temp/10;
	}while(temp!=0);
return sum;
}
 int getBigDigits()
 {
  int big=-9,temp=number;
	do{
	int d=temp%10;
           if (d>big)
           big=d;
	  temp=temp/10;
           }while(temp!=0);
return big;
		}


int getSmallDigits()
{
 int small=9 ,temp=number;
   do{
   int d=temp%10;
      if(d<small)
      small=d;
      temp=temp/10;
      }while(temp!=0);
return small;
}
 
double averageDigits()
{
  return (double)sumOfDigits()/countDigits();
}


}


