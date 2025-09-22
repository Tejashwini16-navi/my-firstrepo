class Book{
String bname;
int bpages;
double price;
}
class MainBook1{
public static void main(String[]args)
{
 Book b1=new Book();
 b1.bname="Freedom";
 b1.bpages=200;
 b1.price=50;

Book b2=new Book();
b2.bname="Mystery";
b2.bpages=400;
b2.price=200;

Book b3=new Book();
b3.bname="Epic";
b3.bpages=1000;
b3.price=450;

System.out.println("Freedom book info:");
System.out.println(b1.bname+","+b1.bpages+","+b1.price);

System.out.println("Mystery book info:");
System.out.println(b2.bname+","+b2.bpages+","+b2.price);

System.out.println("Epic book info:");
System.out.println(b3.bname+","+b3.bpages+","+b3.price);

}
}