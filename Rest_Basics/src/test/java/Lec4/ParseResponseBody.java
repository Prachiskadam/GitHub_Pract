package Lec4;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.Map;

import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONTokener;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;
public class ParseResponseBody {
	@Test
public void testResponse() {
	//Approach1
	given()
	.contentType("Jsondata")
	
	
	.when()
	.get("https://jsonplaceholder.typicode.com/posts/")
	
	
	.then()
	.statusCode(200)
	.header("Content-Type",	"application/json; charset=utf-8")
	.body("[3].title",equalTo("eum et est occaecati")); // index start from 0 hence 3->4
}
//	@Test
//public void testResponseBody() {
//	//Approach1
//	String res = 
//			given()
//	.when()
//	.get("https://jsonplaceholder.typicode.com/posts/")
//	
//	.then()
//	.extract().asString();
////	Assert.assertEquals(res.getStatusCode(),200);
////	Assert.assertEquals(res.header("Content-Type"), "application/json; charset=utf-8");
////	
////	String name = res.jsonPath().get("[3].title").toString();
////	Assert.assertEquals(name, "eum et est occaecati");
//	
//	JSONArray arr = new JSONArray(res);
//	for(int i=0;i<arr.length();i++)
//	{
//		String title = arr.getJSONObject(i).get("title").toString();
//		if(title == "eum et est Prachi occaecati")
//		 return;
//	}
//	
//	System.out.println("Not present");
//}
}
