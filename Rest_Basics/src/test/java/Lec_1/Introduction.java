package Lec_1;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;

import org.testng.annotations.Test;

public class Introduction {

	int id;
//	@Test(priority=1)
//	void getUsers() {
//		given()
//		
//		.when()
//		.get("https://api.restful-api.dev/objects")
//		.then()
//		.statusCode(200)
//		.body("[3].id",equalTo("4"))
//		.log().all();  // dipslay response in console
//	}
	@Test(priority =1)
	void createUser() {
		
		HashMap<String,Object> hm = new HashMap<>();
		hm.put("title", "API Testing");
		hm.put("body", "Post created using Rest Assured");
		 hm.put("id", 1);
		given()
		.contentType("application/json")
		.body(hm)
		.when()
		.post("https://jsonplaceholder.typicode.com/posts");
//		.then()
//		.statusCode(201)
//		.log().all();
	}
	
	@Test(priority =2)
	void getUserId() {
		
		id = given()
		.contentType("application/json")
		
	
		 .when()
		.post("https://jsonplaceholder.typicode.com/posts")
		.jsonPath().getInt("id")
		.then()
		.statusCode(201)
		.log().all();
	}
	
	@Test(priority =3)
	void ChangeId() {
		HashMap<String,Object> hm = new HashMap<>();
		hm.put("title", "API Testing");
		hm.put("body", "Post  Assured");
		 hm.put("id", 1);
		given()
		.contentType("application/json")
		.body(hm)
		.when()
		.post("https://jsonplaceholder.typicode.com/posts"+id)
		.then()
//		.statusCode(201)
		.log().all();
	}
}


