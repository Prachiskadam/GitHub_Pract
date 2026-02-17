package Lec2;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import java.util.HashMap;

import org.json.JSONML;
import org.json.JSONObject;
import org.testng.annotations.Test;

import io.restassured.path.json.JsonPath;

public class Using_Json {

	@Test
	public void postDataUsingJson() {
		
		JSONObject map = new JSONObject();
		map.put("userId", 12);
		map.put("title", "This is yhe title");
		map.put("body", "This is the body");
		
		given()
		.contentType("application/json")
		.body(map.toString())
		
		.when()
		 .post("https://jsonplaceholder.typicode.com/posts")
		
		.then()
		.statusCode(201)
		.body("userId",equalTo(12))
		.body("title",equalTo("This is yhe title"))
		.body("body", equalTo("This is the body"))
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
