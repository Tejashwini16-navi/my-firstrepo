class Car{

String company;
String color;
String price;

void driving()
{
 System.out.println(company+"  car is for driving");
 System.out.println(color+" color car is for driving");
 System.out.println(price+" car is for driving");

}
}
class MainCar{
public static void main(String[]args){

Car c1=new Car();
c1.company="Maruti Suzuki";
c1.color="black";
c1.price="₹4.23L to ₹29.22L";

Car c2=new Car();
c2.company="Mahindra";
c2.color="red";
c2.price="₹7.99L to ₹31.25L";

c1.driving();
c2.driving();

}
}