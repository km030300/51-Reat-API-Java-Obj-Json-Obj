package com.model;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

public class App {
	public static void main(String[] args) throws Exception {
		System.out.println("Hello World!");

		Addrees ad=new Addrees();
		ad.setPin(431121);
		ad.setVillage("pune");
		ad.setState("Maharashtra");
		
		Student st = new Student();

		st.setId(101);
		st.setName("Ram");
		st.setMarks(98.99);
		st.setAdd(ad);

		// Object to JSON Obj

		ObjectMapper om = new ObjectMapper().enable(SerializationFeature.INDENT_OUTPUT);
		String js = om.writeValueAsString(st);
		System.out.println(js);
	}
}
