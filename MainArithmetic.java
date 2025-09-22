class MainArithmetic{

public static void main(String[]args)
{

Arithmetic art=new Arithmetic();
 art.v1=7;
 art.v2=3;

System.out.println("Sum is:"+art.add());
System.out.println("difference is:"+art.sub());
System.out.println("product is:"+art.prod());
System.out.println("quotient is:"+art.div());
System.out.println("remainder is:"+art.rem());

}
}

class Arithmetic{

int v1;
int v2;


int add()
 {
  return v1+v2;
  }
int sub()
 {
 return v1-v2;
  }
int prod()
 {
return v1*v2;
  }
int div()
 {
return v1/v2;
  }
int rem()
 {
return v1%v2;
 }


}