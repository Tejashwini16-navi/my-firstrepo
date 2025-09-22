class User
{
  String fname;
  String lname;
  long mobile;

 User(Facebook fb)
{
}
User(Google g)
{
}
  
 User(String fname,String lname,long mobile)
{
 this.fname=fname;
 this.lname=lname;
 this.mobile=mobile;
}

 void userInfo()
{
  System.out.println("fname is:"+fname);
  System.out.println("lname is:"+lname);
  System.out.println("mobile nor:"+mobile);

}
}

class Facebook
{
}
class Google
{
}
class MainUser1
{
 public static void main(String[]args)
{
  User u1=new User("teju","mn",6364361315L);
  
 Facebook fb=new Facebook();
 User u2=new User(fb);

 Google g=new Google();
 User u3=new User(g);

 u1.userInfo();

}


}