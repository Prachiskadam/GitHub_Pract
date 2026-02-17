package Lec5;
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
public class ParseXMLResponse {

	@Test
	void paseXMlResponse() {
		given()
		
		.when()
		.get("https://www.google.com")
		
		.then()
		.statusCode(200)
		.header("Content-Type",containsString("text/html"))
		.body(containsString("<title>Google</title>"));
	}
}
