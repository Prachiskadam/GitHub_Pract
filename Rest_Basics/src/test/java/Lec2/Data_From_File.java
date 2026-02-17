package Lec2;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;

import org.json.JSONObject;
import org.json.JSONTokener;
import org.testng.annotations.Test;

public class Data_From_File {
	@Test
	public void postDataUsingJson() throws FileNotFoundException {
	
		File f = new File("src/test/java/Lec2/Data.json");
		FileReader fread = new FileReader(f);
		JSONTokener jt = new JSONTokener(fread);
		JSONObject data = new JSONObject(jt);
	
		
		
		given()
		.contentType("application/json")
		.body(data.toString())
		
		.when()
		 .post("https://jsonplaceholder.typicode.com/posts")
		
		.then()
		.statusCode(201)
		.body("userId",equalTo(1))
		.body("title",equalTo("This is the title"))
		.body("body", equalTo("This is the  body content"))
		.log().all();
		
		
	}
	
}
