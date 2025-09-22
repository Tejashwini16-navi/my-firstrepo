class Apple
{
 int price;
 String name;
 double rate;
 
Apple()
{
 System.out.println("Apple object is created");
}

Apple(int price)
{
  this();
  this.price=price;
}

Apple(int price,String name)
{
  this(price);
  this.name=name;
}

Apple(int price,String name,double rate)
{
 this(price,name);
 this.rate=rate;
}
 void appleInfo()
{
 System.out.println("apple price:"+price);
 System.out.println("apple name:"+name);
System.out.println("apple rate:"+rate);
}
}

class MainApple
{
 public static void main(String[]args)
{
 Apple a1=new Apple();
 Apple a2=new Apple(45);
 Apple a3=new Apple(45,"green apple");
Apple a4=new Apple(45,"green apple",90.67);

a1.appleInfo();
System.out.println("--------------------");
a2.appleInfo();
System.out.println("----------------------");
a3.appleInfo();
System.out.println("----------------------------");
a4.appleInfo();
}
}