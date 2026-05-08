package auth;
import static io.restassured.RestAssured.*;

public class OauthTest {
	
	public static void main(String[] args) {
		
		given().queryParams("code", "")
		.queryParams("client_id","" ).queryParams("client_secret", "")
		.queryParams("client_secret", "")
		.queryParams("redirect_uri","")
		.queryParams("grant_type", "")
		.when()
		.post("access Token URL need to give  ");
		
		String response=given().queryParam("accesstoken", "")
		.when().get("https://rahulshettyacademy.com/getCourses.php").asString();
		
		System.out.println(response);
		
	}

}
