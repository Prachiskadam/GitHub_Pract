package Lec2;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.testng.annotations.Test;
public class POstUsingHashmap {

	@Test
	public void postData() {
		HashMap<String,Object>map = new HashMap<>();
		map.put("userId", 12);
		map.put("title", "This is yhe title");
		map.put("body", "This is the body");
		
		given()
		.contentType("application/json")
		.body(map)
		
		.when()
		 .post("https://jsonplaceholder.typicode.com/posts")
		
		.then()
		.statusCode(201)
		.body("userId",equalTo(12))
		.body("title",equalTo("This is yhe title"))
		.body("body", equalTo("This is the body"))
		.log().all();
		
		
	}
	
	@Test(dependsOnMethods = "postData")
	public void deleteData() {
		
		
		given()
		
		.when()
		 .delete("https://jsonplaceholder.typicode.com/posts/12")
		
		.then()
		.statusCode(200);
		
		
	
	}
}
