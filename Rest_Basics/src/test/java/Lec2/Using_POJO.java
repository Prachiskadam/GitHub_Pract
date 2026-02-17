package Lec2;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import java.util.HashMap;

import org.json.JSONML;
import org.json.JSONObject;
import org.testng.annotations.Test;

import io.restassured.path.json.JsonPath;

public class Using_POJO {
	@Test
	public void postDataUsingJson() {
		
		Data_For_POJO data = new Data_For_POJO();
		
		data.setUserId(12);
		data.setTitle("This is the title");
		data.setBody("This is the  body content");
		
		
		given()
		.contentType("application/json")
		.body(data)
		
		.when()
		 .post("https://jsonplaceholder.typicode.com/posts")
		
		.then()
		.statusCode(201)
		.body("userId",equalTo(12))
		.body("title",equalTo("This is the title"))
		.body("body", equalTo("This is the  body content"))
		.log().all();
		
		
	}
	
	@Test()
	public void deleteDataINJson() {
		
		
		given()
		
		.when()
		 .delete("https://jsonplaceholder.typicode.com/posts/12")
		
		.then()
		.statusCode(200);
		
		
	
	}
}
