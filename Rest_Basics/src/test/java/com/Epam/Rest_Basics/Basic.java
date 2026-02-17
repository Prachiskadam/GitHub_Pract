package com.Epam.Rest_Basics;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;

import org.testng.annotations.Test;
public class Basic {

//	@Test
//	void displayData() {
//		given()
//		
//		
//		.when()
//		.get("https://jsonplaceholder.typicode.com/posts")
//		
//		.then()
//		 .statusCode(200)
//		 .log().all();
//		 
//		 
//		
//	}
	
//	@Test
//	void ValidateData() {
//		given()
//		
//		
//		.when()
//		.get("https://jsonplaceholder.typicode.com/posts/1")
//		
//		
//		.then()
//		 .statusCode(200)
//		 .body("id",equalTo(1))
//		 .body("title",equalTo("sunt aut facere repellat provident occaecati excepturi optio reprehenderit"))
//		 .log().all();
//		 
//		 
//		
//	}
//	@Test
//	void QueryParams() {
//		given()
//		.queryParam("userId", 1)
//		
//		.when()
//		.get("https://jsonplaceholder.typicode.com/posts")
//		
//		
//		.then()
//		 .statusCode(200)
//		 .log().all();
//		 
//		 
//		
//	}
	
	
	@Test
	void PathParams() {
		given()
		.pathParam("id", 1)
		
		.when()
		.get("https://jsonplaceholder.typicode.com/posts/{id}")
		
		
		.then()
		 .statusCode(200)
		 .log().all();
		 
		 
		
	}
}

