package ParsePractice_Chatgpt;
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


public class Parse_Json {

	@Test
	public void parseJson() {
		Response res = given()
		
		.when()
		.get("https://jsonplaceholder.typicode.com/posts/1");
		
		JSONObject ob = new JSONObject(res.toString());
		System.out.println("[2].id");
	}
}
