class Flipkart
{
 String userName;
 String password; 
	 Flipkart(String userName,String password)
	    {
            this.userName=userName;
	    this.password=password;
            System.out.println("username:"+userName);
            System.out.println("password:"+password);
	    }

void paymentMode(String upi)
  {
    System.out.println("payment done through upi:"+upi);
  }

void paymentMode(long card)
 {
   System.out.println("payment done through card:"+card);
 }

void paymentMode()
 {
   System.out.println("payment done through:cash on delivery");
 }

 void choosePaymentMode(int option)
{
  switch(option)
   {
  case 1: paymentMode("user@ibl");
          break;
  case 2:paymentMode(123456786109L);
         break;
  case 3:paymentMode();
       break;
default:System.out.println("Invalid payment option");
   }
}
}

class MainUserFlipkart
{
public static void main(String[]args)
{
  Flipkart f1=new Flipkart("Tejashwini","Teju@2003");
 f1.choosePaymentMode(1);
 f1.choosePaymentMode(2);
 f1.choosePaymentMode(3);

}
}
