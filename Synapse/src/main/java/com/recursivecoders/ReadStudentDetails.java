package com.recursivecoders;

import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

public class ReadStudentDetails {
public static void main(String[] args)throws Exception {
	List<StudentDetails> student=new ArrayList<StudentDetails>();
	JSONParser j=new JSONParser();
	FileReader fr=new FileReader("C:\\Users\\DELL\\eclipse-workspace\\Synapse\\src\\main\\resources\\StudentDetails.json");
//	JSONArray jsonarr = new JSONArray()parser.parse(fr);
	Object o = j.parse(fr);
	JSONArray jsonarr = (JSONArray) o;

	for(Object obj:jsonarr) {
		JSONObject jsonbj=(JSONObject)obj;
		String id=(String)jsonbj.get("id");
		String name=(String)jsonbj.get("name");
		String per=(String)jsonbj.get("per");
		
		StudentDetails std=new StudentDetails(id,name,per);
		student.add(std);
		//display the student records
		for(StudentDetails st:student)
		{
			System.out.println(st);
		}
		
		
		
	}
}
}
