package api_automation;


import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import payload.PayloadforApis;
import static org.hamcrest.Matchers.*;


import static io.restassured.RestAssured.*;

import org.testng.Assert;
import org.testng.annotations.Test;

public class ApiPostMethod_TokenApi {

	@Test
	public void tokenapi() {
		
		RestAssured.baseURI= "https://reqres.in/api";
		
		Response postresponse = given().header("Content-Type", "application/json").
		        header("x-api-key", "reqres-free-v1").
		        body(PayloadforApis.tokenapi()).
		        log().all().
		when().post("/login").
		then().statusCode(200).extract().response();
	
		System.out.println("Response: " + postresponse.asPrettyString());
		Assert.assertEquals(postresponse.jsonPath().getString("token"), "QpwL5tke4Pnpja7X4");
		
		Assert.assertEquals(postresponse.getStatusCode(), 200);
		
		JsonPath js = new JsonPath(postresponse.asString());
		
		 String token = js.getString("token");
	     System.out.println("token: " + token);
	        
	     // Successful Login with Valid Credentials. Status Code: 200 OK
	     // Missing Password. I have recived "Expected status code <200> but was <400>."  ->Status Code: 400 Bad Request.
	     // Missing Email. "I have recived "Expected status code <200> but was <400>."  ->Status Code: 400 Bad Request.
	     // Invalid Email Format. I have recived "Expected status code <200> but was <400>". Status Code: ->400 Bad Request.
	     // Wrong Password. I have recived  "Response: Token got genarated passing the wrong password". "token": "QpwL5tke4Pnpja7X4".  ->Status Code: 401 Unauthorized.
	     // Unregistered Email. I have recived  "Expected status code <200> but was <400>". ->Status Code: 401 Unauthorized.
	     // Empty Email and Password. I have recived "Expected status code <200> but was <400>". ->Status Code: 400 Bad Request
	     
	}
	
	@Test
	public void missing_the_password() {
RestAssured.baseURI= "https://reqres.in/api";
		
		Response postresponse = given().header("Content-Type", "application/json").
		        header("x-api-key", "reqres-free-v1").
		        body("{email\": \"eve.holt@reqres.in\", \"password\": \"\"}").
		        log().all().
		when().post("/login").
		then().statusCode(200).extract().response();
	
		System.out.println("Response: " + postresponse.asPrettyString());
		
	}
	
	@Test
	public void missing_the_email() {
		RestAssured.baseURI= "https://reqres.in/api";
				
				Response postresponse = given().header("Content-Type", "application/json").
				        header("x-api-key", "reqres-free-v1").
				        body("{email\": \"\", \"password\": \"cityslicka\"}").
				        log().all().
				when().post("/login").
				then().statusCode(200).extract().response();
			
				System.out.println("Response: " + postresponse.asPrettyString());
				
			}
	
	@Test
	public void invalid_email_formate() {
		RestAssured.baseURI= "https://reqres.in/api";
				
				Response postresponse = given().header("Content-Type", "application/json").
				        header("x-api-key", "reqres-free-v1").
				        body("{email\": \"ashok@gmail.com\", \"password\": \"cityslicka\"}").
				        log().all().
				when().post("/login").
				then().statusCode(200).extract().response();
			
				System.out.println("Response: " + postresponse.asPrettyString());
				
			}
	
	@Test
	public void passing_the_wrong_password() {
		RestAssured.baseURI= "https://reqres.in/api";
				
				Response postresponse = given().header("Content-Type", "application/json").
				        header("x-api-key", "reqres-free-v1").
				        body("{email\": \"eve.holt@reqres.in\", \"password\": \"cjkaueiie\"}").
				        log().all().
				when().post("/login").
				then().statusCode(200).extract().response();
			
				System.out.println("Response: " + postresponse.asPrettyString());
				
			}
	
	@Test
	public void passing_the_emapty_email_password() {
		RestAssured.baseURI= "https://reqres.in/api";
				
				Response postresponse = given().header("Content-Type", "application/json").
				        header("x-api-key", "reqres-free-v1").
				        body("{email\": \"\", \"password\": \"\"}").
				        log().all().
				when().post("/login").
				then().statusCode(200).extract().response();
			
				System.out.println("Response: " + postresponse.asPrettyString());
				
			}
}
