package com.recursivecoders;
public class StudentDetails  {
 String id;
 String name;
 String per;

     StudentDetails(String id,String name,String per){
    	 this.id=id;
    	 this.name=name;
    	 this.per=per;
     }
     public String toString() {
    	 System.out.println("id:"+id);
    	 System.out.println("name:"+name);
    	 System.out.println("per:"+per);
    	 return "";
     }
}
