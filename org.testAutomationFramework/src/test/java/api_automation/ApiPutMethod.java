package api_automation;

import static io.restassured.RestAssured.given;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import payload.PayloadforApis;

public class ApiPutMethod {

	@Test
	public void putcall() {
		
        RestAssured.baseURI= "https://reqres.in/api";
		
		Response putresponse = given().header("Content-Type", "application/Json").log().all().
				header("x-api-key", "reqres-free-v1").
			
				body(PayloadforApis.putapicall()).
				
				when().put("/users/id=490").
				then().statusCode(200).
				extract().response();
		
		System.out.println("Response: " + putresponse.asPrettyString());
		Assert.assertEquals(putresponse.getStatusCode(), 200);
		//Assert.assertEquals(putresponse.getStatusCode(), 201);
		Assert.assertEquals(putresponse.jsonPath().getString("name"), "John Doe");
		//Assert.assertEquals(putresponse.jsonPath().getString("name"), "ashok");
		Assert.assertEquals(putresponse.jsonPath().getString("job"), "Designer");
		
		JsonPath js = new JsonPath(putresponse.asString());
		 String name = js.getString("name");
	        String job = js.getString("job");
	       
	        System.out.println("Name: " + name);
	        System.out.println("Job: " + job);
	        
	        // Verified that an existing user’s details are updated successfully. i got "200 Ok status code"
	        // Update with Only name Field. i have recived "expected [Designer] but found [null]".  "should recive 400 bad request".
	        // Update with Only job Field. i have recived "expected [John Doe] but found [null]".  "should recive 400 bad request".
	        // Update with Empty Strings. i have recived " expected [John Doe] but found []". "should recive 400 bad request"/ "Error: "name" and "job" cannot be empty."
	        // Update Non-Existing User (EX-0,5669888). I have recived success response. Status code sholud be 404 not found.
	        // Update with Special Characters. i have recive expected "[John Doe] but found [*&^%$$$$]" 
	        // Missing Content-Type Header. i have recived Error: expected [John Doe] but found [null]. But expected "415 Unsupported Media Type"
	        // Missing the Json Header, passing the Xml. I have recived Error: expected [John Doe] but found [null]. But Expected "415 Unsupported Media Type"
	        // I have verified same Id value for Get method. i have recived 404 not found.
	        
	}
	
	@Test
public void missing_job() {
        RestAssured.baseURI= "https://reqres.in/api";
		
		Response putresponse = given().header("Content-Type", "application/Json").log().all().
				header("x-api-key", "reqres-free-v1").
			
				body("{name\": \"John Doe\", \"job\": \"\"}").
				
				when().put("/users/id=521").
				then().statusCode(200).
				extract().response();
		
		System.out.println("Response: " + putresponse.asPrettyString());
		Assert.assertEquals(putresponse.getStatusCode(), 200);
}
	@Test
	public void missing_name() {
        RestAssured.baseURI= "https://reqres.in/api";
		
		Response putresponse = given().header("Content-Type", "application/Json").log().all().
				header("x-api-key", "reqres-free-v1").
			
				body("{name\": \"\", \"job\": \"Designer\"}").
				
				when().put("/users/id=521").
				then().statusCode(200).
				extract().response();
		
		System.out.println("Response: " + putresponse.asPrettyString());
		Assert.assertEquals(putresponse.getStatusCode(), 200);
}
	@Test
	public void passing_empty_body() {
        RestAssured.baseURI= "https://reqres.in/api";
		
		Response putresponse = given().header("Content-Type", "application/Json").log().all().
				header("x-api-key", "reqres-free-v1").
			
				body("{name\": \"\", \"job\": \"\"}").
				
				when().put("/users/id=521").
				then().statusCode(200).
				extract().response();
		
		System.out.println("Response: " + putresponse.asPrettyString());
		Assert.assertEquals(putresponse.getStatusCode(), 200);
}
	@Test
public void passing_Non_Existing_User_id() {
		
        RestAssured.baseURI= "https://reqres.in/api";
		
		Response putresponse = given().header("Content-Type", "application/Json").log().all().
				header("x-api-key", "reqres-free-v1").
			
				body("{name\": \"John Doe\", \"job\": \"Designer\"}").
				
				when().put("/users/id=490897").
				then().statusCode(200).
				extract().response();
		
		System.out.println("Response: " + putresponse.asPrettyString());
		Assert.assertEquals(putresponse.getStatusCode(), 200);
}
	
	@Test
public void missing_contetnt_header() {
		
        RestAssured.baseURI= "https://reqres.in/api";
		
		Response putresponse = given().
				//header("Content-Type", "application/Json").
				log().all().
				header("x-api-key", "reqres-free-v1").
			
				body("{name\": \"John Doe\", \"job\": \"Designer\"}").
				
				when().put("/users/id=490897").
				then().statusCode(200).
				extract().response();
		
		System.out.println("Response: " + putresponse.asPrettyString());
		Assert.assertEquals(putresponse.getStatusCode(), 200);
}
	@Test
	public void User_id_validation_with_getcall() {
		RestAssured.baseURI= "https://reqres.in/api";
		 
		 Response response = given().log().all().
			 header("x-api-key", "reqres-free-v1").
		     queryParam("id", "521").
			 when().get("/users").
			 then().statusCode(200).
			 extract().response();
		 
			System.out.println("Response: " + response.asPrettyString());
	}
	
}
