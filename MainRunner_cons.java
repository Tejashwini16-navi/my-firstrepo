class Pen
{

}

 class Book
{
 Book()
  {
  System.out.println("book object is created");
	}
}

class Bag
{
 Bag(String name)
 {
System.out.println("bag object is created");
System.out.println("bage name is:"+name);
  }
}

class MainRunner_cons{
public static void main(String[]args)
{
 Book bk1=new Book();
 Bag bg1=new Bag("wrogn");
 Pen p1=new Pen();

}
}