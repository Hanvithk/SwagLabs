package payload;

public class PayloadforApis {

	public static String postapicall() {
		return"{\r\n"
				+ "    \"name\": \"John Doe\",\r\n"
				+ "    \"job\": \"Developer\"\r\n"
				+ "}";
	}
	
	public static String putapicall() {
		 return "{\r\n"
		 		+ "    \"name\": \"John Doe\",\r\n"
		 		+ "    \"job\": \"Designer\"\r\n"
		 		+ "}";}
	
	public static String tokenapi() {
		return "{\r\n"
				+ "    \"email\": \"eve.holt@reqres.in\",\r\n"
				+ "    \"password\": \"cityslicka\"\r\n"
				+ "}";
	}
}
