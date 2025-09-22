package com.recursivecoders;

import java.io.FileReader;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

public class StudentJson {
 int Studentid;
 String Studentname;
 int Studentage;
 
   StudentJson(long Studentid,String Studentname,long Studentage){
	   this.Studentid=(int) Studentid;
	   this.Studentname=Studentname;
	   this.Studentage=(int) Studentage;
   }
  
   public void display() {
	   System.out.println("id:"+Studentid);
	   System.out.println("name:"+Studentname);
	   System.out.println("age:"+Studentage);
   }
   
   public static void main(String[] args) throws Exception {
	JSONParser j=new JSONParser();
	FileReader f=new FileReader("C:\\Users\\DELL\\eclipse-workspace\\Synapse\\src\\main\\resources\\Student.json");
	Object o=j.parse(f);
	JSONObject details=(JSONObject)o;
	
	long Studentid=(long)details.get("Studentid");
	String Studentname=(String)details.get("Studentname");
    long Studentage=(long)details.get("Studentage");
	
	
	StudentJson sj=new StudentJson(Studentid,Studentname,Studentage);
	sj.display();
	
}
}
