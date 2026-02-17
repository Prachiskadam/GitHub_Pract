package com.Epam.Rest_Basics;

import static io.restassured.RestAssured.given;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.testng.annotations.Test;

public class PostExample {
	String ti;
	HashMap<String,Object>data = new HashMap<>();
	@Test(priority=1)
	void CreateData() {
		

				data.put("id",101);
				data.put("title", "kadam");
				data.put("body", "wsedrftgyhujik");
				
		
		given()
		.contentType("application/json")
		.body(data)
		
		.when()
		.post("https://jsonplaceholder.typicode.com/posts")
		
		
		.then()
		 .statusCode(201);
//		 .log().all();
		 
		 
		
	}
	@Test(priority =2,dependsOnMethods="CreateData")
void UpdateData() {
		
//		HashMap<String,Object>data = new HashMap<>();
//				data.put("id",1);
//				data.put("UserId",1);
				data.put("title", "Prachikadam");
				data.put("body", "This is new body");
				
		
		given()
		.contentType("application/json")
		.body(data)
		
		.when()
		.put("https://jsonplaceholder.typicode.com/posts/2")
		
		
		.then()
		.statusCode(200)
		 .log().all();
//		System.out.println("Hello");
		 
		 
		
	}
	
List<Object>list = new ArrayList<>();
	@Test(priority = 3)
	void AbstractData() {
		
//		HashMap<String,Object>data = new HashMap<>();
//				data.put("id",201);
//				data.put("title", "kadam");
//				data.put("body", "wsedrftgyhujik");
//				
		
		 list = given()
		.contentType("application/json")
		.body(data)
		
		.when()
		.get("https://jsonplaceholder.typicode.com/posts")
		
		
		.then()
		 .extract()
		 .jsonPath()
		 .getList("id");
		 
		 //.log().all();
		System.out.println(list) ;
		
	}

}
