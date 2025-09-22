class Engine
{
   String type;
   int cc;
   int cyn;

     Engine(String type,int cc,int cyn)
	{
           this.type=type;
	   this.cc=cc;
	   this.cyn=cyn;

	}

void displayEngine()
{
  System.out.println("engine type:"+this.type);
  System.out.println("engine cc:"+this.cc);
  System.out.println("engine Cyn:"+this.cyn);
}
}
class Car
{
  String brand;
  String color;
  double price;
  Engine engine;
     
     Car(String brand,String color,double price,Engine engine)

	 {
	   this.brand=brand;
 	   this.color=color;
	   this.price=price;
	   this.engine=engine;
	 }

void displayCar()
{
  System.out.println("Car brand:"+this.brand);
  System.out.println("Car color:"+this.color);
  System.out.println("Car price:"+this.price);
}
}

class MainClass
{
 public static void main(String[]args)
{
  Engine e=new Engine("petrol",600,4);
  Car c=new Car("Mahindra","black",100000,e);

  c.displayCar();
  c.engine.displayEngine();



}

}



