class Flipkart
{
 String userName;
 String password;

      Flipkart(String username,String password)
      {  
        this.userName=userName;
	this.password=password;
        System.out.println("username:"+username);
        System.out.println("password:"+password);
       }
  
void payment (String upi)
{
 System.out.println("Payment done using upi id:"+upi);

}
 void payment(long card,int expiry)
{
 System.out.println("payment done by card:" +card+ " expires on:"+expiry);

}
 void payment()
  {
   System.out.println("payment is done using:cash on delivery");
  }
 switch(int option)
{
  case 1: payment("7809091862@ybl");
           break;

  case 2:payment(35244257658l, 12-02-2029);
         break;

 case 3: payment()
         break;

 default:System.out.println("not any payment mode");
}
}

class MainFlipkartPayment
{
 public static void main(String[]args)
{
 Flipkart f1=new Flipkart("Tejashwini","teju@2003");

 
  System.out.println(1)

     
     

}
}