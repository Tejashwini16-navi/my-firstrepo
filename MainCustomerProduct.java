class Product
{
  int id;
  String name;
  double price;
   
  Product(int id, String name, double price)
{
 this.id=id;
 this.name=name;
 this.price=price;
} 
  void productInfo()
   {
    System.out.println("product id:"+id);
    System.out.println("product name:"+name);
    System.out.println("product price:"+price);
   }
}
class Customer{
 
int id;
String name;
long mob;

Customer(int id,String name,long mob)
{
 this.id=id;
 this.name=name;
 this.mob=mob;
}

void customerInfo()
{
 System.out.println("Customer id:"+id);
System.out.println("Customer name:"+name);
System.out.println("Customer mob:"+mob);
}
}
class MainCustomerProduct
{
 public static void main(String[]args)
{
 Product p1=new Product(123,"mobile",14.789);
 Product p2=new Product(145,"laptop",34.567);
 p1.productInfo();
System.out.println("-----------------");
p2.productInfo();

Customer c1=new Customer(678,"Raju",9164864301L);
Customer c2=new Customer(890,"Rohan",8722375799L);
 c1.customerInfo();
System.out.println("-----------------");
c2.customerInfo();

}

}