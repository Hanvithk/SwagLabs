package api_automation;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

import java.util.List;
import java.util.Map;


public class ApiGetMethod {

	@Test
	public void getcall() {
		 RestAssured.baseURI= "https://reqres.in/api";
		 
		Response getresponse = given().
				header("x-api-key", "reqres-free-v1").
				log().all().
				queryParams("page", 1).
		 when().get("/users").
		 then().statusCode(200).assertThat().extract().response();
		
		System.out.println(getresponse.asPrettyString()); 
		
		  Assert.assertEquals(getresponse.jsonPath().getInt("page"),1);
	        Assert.assertEquals(getresponse.jsonPath().getInt("per_page"), 6);
	        Assert.assertEquals(getresponse.jsonPath().getInt("total"), 12);
	        Assert.assertEquals(getresponse.jsonPath().getInt("total_pages"), 2);
	        
	        List<Map<String, Object>> users = getresponse.jsonPath().getList("data");
	        
	        for (Map<String, Object> user : users) {
	            int id = (int) user.get("id");
	            String email = (String) user.get("email");
	            String firstName = (String) user.get("first_name");
	            String lastName = (String) user.get("last_name");
	            String avatar = (String) user.get("avatar");
	            
	            System.out.println("ID: " + id);
	            System.out.println("Email: " + email);
	            System.out.println("First Name: " + firstName);
	            System.out.println("Last Name: " + lastName);
	            System.out.println("Avatar: " + avatar);
	            System.out.println("---------------------------");
	
	            // I have verified with passing the wrong headers also it's working fine.  [key : "x-api-key", Value: "reqres-free-v.] 
	            // i have verified Uri "http" instead of "https" it's working fine.
	            
	            // Verify Successful GET Request. "Status Code: 200 OK"
	            // Verify Pagination "/api/users?page=2"-> Status Code: 200
	            // Verify per_page Count.
	            // Verify User Details Fields
	            // Request Non-Existent Page. I have recived "AssertionError: expected [12] but found [2]".
	            // Invalid Query Parameter. 
	            // Verify the x-api-key. if we not passing this i have recived acual response. But expected is "error": "Missing API key", Status code should be.401 Unauthorized.
                 
	            // index.html reports:  "file:///C:/C-Drive/hanveth/org.testAutomationFramework/test-output/index.html#"
	            // emailable-report.html:  "file:///C:/C-Drive/hanveth/org.testAutomationFramework/test-output/emailable-report.html"
	        }
	        
	}
	
	@Test
	public void using_wrongheaders() {
		RestAssured.baseURI= "https://reqres.in/api";
		 
		 Response response = given().log().all().
			 header("x-api-key", "reqres-abcgdhd").
		     
			 when().get("/users").
			 then().statusCode(200).
			 extract().response();
		 
			System.out.println("Response: " + response.asPrettyString());
	}
	
	@Test
	public void not_passingthe_x_Api_key_Header() {
		RestAssured.baseURI= "https://reqres.in/api";
		 
		 Response response = given().log().all().
			 //header("x-api-key", "reqres-free-v1").
		     
			 when().get("/users").
			 then().statusCode(200).
			 extract().response();
		 
			System.out.println("Response: " + response.asPrettyString());
	}
	
	@Test
	public void passingthe_Non_Existent_page() {
		 RestAssured.baseURI= "https://reqres.in/api";
		 
			Response getresponse = given().
					header("x-api-key", "reqres-free-v1").
					log().all().
					queryParams("page", 15).
			 when().get("/users").
			 then().statusCode(200).assertThat().extract().response();
			
			System.out.println(getresponse.asPrettyString()); 
	}
	
	@Test
	public void invalid_query_params() {
		 RestAssured.baseURI= "https://reqres.in/api";
		 
			Response getresponse = given().
					header("x-api-key", "reqres-free-v1").
					log().all().
					queryParams("page", "abdh").
			 when().get("/users").
			 then().statusCode(200).assertThat().extract().response();
			
			System.out.println(getresponse.asPrettyString()); 
	}
	
}
