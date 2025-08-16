package api_automation;


import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import payload.PayloadforApis;


import static io.restassured.RestAssured.*;


import org.testng.Assert;
import org.testng.annotations.Test;

public class ApiPostMethod {

	@Test
	public void postcall() {
		RestAssured.baseURI= "https://reqres.in/api";
		
		Response postresponse = given().log().all().
				header("Content-Type", "application/json").
				header("x-api-key", "reqres-free-v1").
		body(PayloadforApis.postapicall()).
		when().post("/users").
		
		then().statusCode(201).extract().response();
		System.out.println("Response: " + postresponse.asPrettyString());
		System.out.println(postresponse.headers());
		System.out.println(postresponse.getHeader("Content-Type"));
		
		Assert.assertEquals(postresponse.getStatusCode(), 201);
		//Assert.assertEquals(postresponse.getStatusCode(), 200);
		Assert.assertEquals(postresponse.jsonPath().getString("name"), "John Doe");
		//Assert.assertEquals(postresponse.jsonPath().getString("name"), "ashok");
		Assert.assertEquals(postresponse.jsonPath().getString("job"), "Developer");
		//Assert.assertEquals(postresponse.jsonPath().getString("job"), "Doctor");
		Assert.assertNotNull(postresponse.jsonPath().getString("id"));
		Assert.assertNotNull(postresponse.jsonPath().getString("createdAt"));
		
		JsonPath js = new JsonPath(postresponse.asString());

		 String name = js.getString("name");
	        String job = js.getString("job");
	        String id = js.getString("id");
	        String createdAt = js.getString("createdAt");

	        System.out.println("Name: " + name);
	        System.out.println("Job: " + job);
	        System.out.println("ID: " + id);
	        System.out.println("Created At: " + createdAt);
	        
		// I have Verified that a user is created successfully with valid name and job
	    // I have Verified that API returns an error when name and job is missing. "expected [John Doe] but found []", "expected [Developer] but found []"
	    // I have verified diffrent name it's not working. if have used "ashok" insted of "John Doe" it's blindly fixed with "John Doe" name.
	    // I have verified diffrent job it's not working. if have used "Actres" insted of "Developer" it's blindly fixed with "Developer" job.
	    // I have verified in Postman without passing the any values it's working fine with status code 201."
		// If we are passing the status code 200 it should failed. "Expected status code <200> but was <201>."
	   // I have Verified that API handles empty strings.  "recived [John Doe] but found []". "But expected 400 bad request"
	   // if we are passing the worng url it's not working it's geting 404 NotFound
	   // I have verified with special cherectrs i got this "expected [Developer] but found [&^%$###]"
	   // I have verified with out passing the header ("Content-Type", "Application;Json"), i got success response, but expected is 415 Unsupported Media Type.
   
	}
	
	@Test
	public void missing_job_name() {
		RestAssured.baseURI= "https://reqres.in/api";
		
		Response postresponse = given().log().all().
				header("Content-Type", "application/json").
				header("x-api-key", "reqres-free-v1").
		body("{name\": \"\", \"job\": \"\"}").
		when().post("/users").
		
		then().statusCode(201).extract().response();
		System.out.println("Response: " + postresponse.asPrettyString());
}
	
	@Test
	public void passing_different_name() {
		RestAssured.baseURI= "https://reqres.in/api";
		
		Response postresponse = given().log().all().
				header("Content-Type", "application/json").
				header("x-api-key", "reqres-free-v1").
		body("{name\": \"ashok\", \"job\": \"Developer\"}").
		when().post("/users").
		
		then().statusCode(201).extract().response();
		System.out.println("Response: " + postresponse.asPrettyString());
}
	@Test
	public void passing_different_job() {
		RestAssured.baseURI= "https://reqres.in/api";
		
		Response postresponse = given().log().all().
				header("Content-Type", "application/json").
				header("x-api-key", "reqres-free-v1").
		body("{name\": \"John Doe\", \"job\": \"Doctors\"}").
		when().post("/users").
		
		then().statusCode(201).extract().response();
		System.out.println("Response: " + postresponse.asPrettyString());
}
	
	@Test
	public void passing_200_status_code() {
		RestAssured.baseURI= "https://reqres.in/api";
		
		Response postresponse = given().log().all().
				header("Content-Type", "application/json").
				header("x-api-key", "reqres-free-v1").
		body("{name\": \"John Doe\", \"job\": \"Developer\"}").
		when().post("/users").
		
		then().statusCode(200).extract().response();
		System.out.println("Response: " + postresponse.asPrettyString());
}
	@Test
	public void passing_worng_endoin() {
		RestAssured.baseURI= "https://reqres.in/api";
		
		Response postresponse = given().log().all().
				header("Content-Type", "application/json").
				header("x-api-key", "reqres-free-v1").
		body("{name\": \"John Doe\", \"job\": \"Developer\"}").
		when().post("/hello").
		
		then().statusCode(201).extract().response();
		System.out.println("Response: " + postresponse.asPrettyString());
}
	@Test
	public void passing_special_characters_body() {
		RestAssured.baseURI= "https://reqres.in/api";
		
		Response postresponse = given().log().all().
				header("Content-Type", "application/json").
				header("x-api-key", "reqres-free-v1").
		body("{name\": \"%&#*###\", \"job\": \"%$#%%%W\"}").
		when().post("/users").
		
		then().statusCode(200).extract().response();
		System.out.println("Response: " + postresponse.asPrettyString());
}
	@Test
	public void missing_Content_header() {
		RestAssured.baseURI= "https://reqres.in/api";
		
		Response postresponse = given().log().all().
				//header("Content-Type", "application/json").
				header("x-api-key", "reqres-free-v1").
		body("{name\": \"John Doe\", \"job\": \"Developer\"}").
		when().post("/users").
		
		then().statusCode(201).extract().response();
		System.out.println("Response: " + postresponse.asPrettyString());
}
	
}
