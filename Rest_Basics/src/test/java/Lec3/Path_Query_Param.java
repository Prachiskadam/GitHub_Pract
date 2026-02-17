package Lec3;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;

import org.json.JSONObject;
import org.json.JSONTokener;
import org.testng.annotations.Test;
public class Path_Query_Param {
	
//https://jsonplaceholder.typicode.com/posts?page=2&id=3
	@Test
	public void useParam() {
	given()
	.pathParam("mypath","posts") // path paramter
	.queryParam("page",2) //query paramter
	.queryParam("id",3) // query paramter
	.when()
	 .get("https://jsonplaceholder.typicode.com/{mypath}")
	.then()
	.statusCode(200)
	.log().all();
}
}
