package com.rc.utilities;

import java.io.FileReader;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

public class ReadJsonData {
public static void main(String[] args) throws Exception{
	JSONParser j=new JSONParser();
	FileReader f=new FileReader("C:\\Users\\DELL\\eclipse-workspace\\JsonProject\\src\\mydata.json");
	Object o=j.parse(f);
	//5. Convert the parsing object to Json Object
			JSONObject details = (JSONObject) o;
			
			//6. Read the data from the Json File
			String username = (String)details.get("username");
			String password = (String)details.get("password");
			Long Age = (Long)details.get("Age");
			//7.Print the data:
			
			System.out.println("Name :" + username);
			System.out.println("Password :" + password);
			System.out.println("age:"+Age);

}
}
