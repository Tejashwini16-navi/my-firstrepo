class Book
{
  Page p;

        Book()
	{
          p=new Page();
		}

void writing()
{
  p.page();
 System.out.println("20 pages in Book");
}
}
class Page
{
  void page()
{
 System.out.println("20 pages");
}
}
class MainComposition1
{
 public static void main(String[]args)
{
  Book b1=new Book();
  Book b2=new Book();

b1.writing();
b2.writing();


}
}

