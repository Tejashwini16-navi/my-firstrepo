package com.recursivecoders;

import java.io.FileReader;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

public class JsonReader {
	public static void main(String[] args)throws Exception {
		JSONParser j=new JSONParser();
		FileReader f=new FileReader("C:\\Users\\DELL\\eclipse-workspace\\Synapse\\src\\main\\resources\\productinfo.json");
		Object o=j.parse(f);
		
		JSONObject details=(JSONObject)o;
		String productname=(String)details.get("productname");
		Integer productid=(Integer)details.get("productid");
		String productprice=(String)details.get("productprice");
		System.out.println("Pname:"+productname);
		System.out.println("Pid:"+productid);
		System.out.println("Pprice:"+productprice);
	}
}
