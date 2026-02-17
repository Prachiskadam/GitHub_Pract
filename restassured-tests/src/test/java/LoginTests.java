import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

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
public class LoginTests {

	@Test
	void GetUserDetailsTest()
	{
		
		Response res = given()
		
		.when()
		.get("https://jsonplaceholder.typicode.com/posts/1");
		
		Assert.assertEquals(res.statusCode(),200);
		System.out.println(res.statusCode());
		String contentType = res.contentType();
		Assert.assertEquals(contentType,"application/json; charset=utf-8");
		System.out.println(contentType);
	int id = res.jsonPath().getInt("id");
		Assert.assertEquals(id,1);
		
		
	}
}
