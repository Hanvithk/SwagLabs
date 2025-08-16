package api_automation;

import static io.restassured.RestAssured.given;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class ApiGetMethod2 {

	@Test
	public void getcall2() {
		 RestAssured.baseURI= "https://reqres.in/api";
		 
		 Response response = given().log().all().
			 header("x-api-key", "reqres-free-v1").
		     queryParam("id", "1").
			 when().get("/users").
			 then().statusCode(200).
			 extract().response();
		 
			System.out.println("Response: " + response.asPrettyString());	
			int id = response.jsonPath().getInt("data.id");
		    String email = response.jsonPath().getString("data.email");
		    String firstName = response.jsonPath().getString("data.first_name");
		    String lastName = response.jsonPath().getString("data.last_name");
		    
			    Assert.assertEquals(id, 1);
			    Assert.assertEquals(email, "george.bluth@reqres.in");
			    Assert.assertEquals(firstName, "George");
			    Assert.assertEquals(lastName, "Bluth");
			    
			      // I have verified with passing the wrong headers also it's working fine.  [key : "x-api-key", Value: "reqres-free-v.] 
	             // i have verified Uri "http" instead of "https" it's working fine. [https://reqres.in/api/users/?id=1]
			    
			    // Status Code Validation "Status code should be 200."
			    // Verify the x-api-key. if we not passing this i have recived acual response. But expected is "error": "Missing API key", Status code should be.401 Unauthorized.
			    // User Data Validation Complited.
			    // Email Format Validation Complited.
			    // Name Fields Validation Complited.
			
	}
	
	@Test
	public void using_wrongheaders() {
		RestAssured.baseURI= "https://reqres.in/api";
		 
		 Response response = given().log().all().
			 header("x-api-key", "reqres-abcgdhd").
		     queryParam("id", "1").
			 when().get("/users").
			 then().statusCode(200).
			 extract().response();
		 
			System.out.println("Response: " + response.asPrettyString());
	}
	
	@Test
	public void notpassingthex_Api_key_Header() {
		RestAssured.baseURI= "https://reqres.in/api";
		 
		 Response response = given().log().all().
			 //header("x-api-key", "reqres-free-v1").
		     queryParam("id", "1").
			 when().get("/users").
			 then().statusCode(200).
			 extract().response();
		 
			System.out.println("Response: " + response.asPrettyString());
	}
}
