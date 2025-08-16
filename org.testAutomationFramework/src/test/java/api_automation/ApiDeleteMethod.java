package api_automation;

import io.restassured.RestAssured;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

import org.testng.Assert;
import org.testng.annotations.Test;

public class ApiDeleteMethod {

	@Test
	public void deletecall() {
		
		RestAssured.baseURI= "https://reqres.in/api/users/?id=586";
		
		Response deleteresponse = 
				given().
				 header("x-api-key", "reqres-free-v1").
		when().
		       delete("/users/?/id=797").
		then().
		         statusCode(204).extract().response();
		System.out.println("Response: " + deleteresponse.asPrettyString());
		Assert.assertEquals(deleteresponse.getStatusCode(), 204);
		//Assert.assertEquals(deleteresponse.getStatusCode(), 200);
		
		//Status Code Validation → Checks 204 No Content on delete.

		//Response Body Validation → Not needed here because 204 means no body, but if API returns a message, you can check it.

		//Header Validation → i have verified with using the header it's failed.

		//Follow-up GET Check → Ensures the resource is truly deleted by expecting 404 Not Found.
		

	}
	
	@Test
	public void user_validation_using_getcall() {
		RestAssured.baseURI= "https://reqres.in/api";
		 
		 Response response = given().log().all().
			 header("x-api-key", "reqres-abcgdhd").
			 queryParam("id", "797").
			 when().get("/users").
			 then().statusCode(200).
			 extract().response();
		 
			System.out.println("Response: " + response.asPrettyString());
	}
}
