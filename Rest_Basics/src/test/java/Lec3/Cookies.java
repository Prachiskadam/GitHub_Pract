package Lec3;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.Map;

import org.json.JSONObject;
import org.json.JSONTokener;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;
public class Cookies {
//
//	@Test
//	public void verifyCookies() {
//	
//	given()
//	
//	.when()
//	.get("https://www.google.com/?zx=1770740524109&no_sw_cr=1")
//	
//	.then()
//	.cookie("AEC","AaJma5usRedRZleVhREBKKuqYqIJ9lggQA7MSxCFDP5R_dGUDthzOKKrJg")
//	.log().all();
//	}
	
//	@Test
//	public void GetCookieValue() {
//	
//	Response res = given()
//	
//	.when()
//	.get("https://www.google.com/?zx=1770740524109&no_sw_cr=1");
//	
//	String val = res.getCookie("AEC");
//	System.out.println(val);
//	}
	
//	@Test
//	public void GetCookieInfo() {
//	
//	Response res = given()
//	
//	.when()
//	.get("https://www.google.com");
//	
//	String ansq = res.getCookie("AEC");
//	System.out.println(ansq);  // get specific cookie
//	Map<String,String>map = res.getCookies();
//	System.out.println(map.keySet());
//	
//	for(String k:map.keySet())
//	{
//		String ans = res.getCookie(k);
//		System.out.println(ans);
//	}
//	
//	}
	
//	@Test
//	public void testHeaders() {
//	
//     given()
//	
//	.when()
//	.get("https://www.google.com")
//	
//	.then()
//	.header("Content-Type","text/html;charset=ISO-8859-1")
//	.and()
//	.header("content-Encoding","gzip")
//	.and()
//	.header("Server","gws");
//	
//	}
	
	@Test
	public void getHeaders() {
	
    given()
	
	.when()
	.get("https://www.google.com")
	
	

//	
	//get all headers
//	Headers myHeaders = res.getHeaders();
//	for(Header h :myHeaders)
//	{
//		System.out.println(h.getName()+"   "+h.getValue());
//	}
	.then()
//	.log().body();
//    .log().headers();
    .log().all();
	}
}

	
