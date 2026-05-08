import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import org.testng.Assert;

import files.Payload;

public class Basics {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// validate if add aplace api is working as expected

		// given -all input details
		// when -submit the API -resource,http method
		// Then -validate the response

		RestAssured.baseURI = "https://rahulshettyacademy.com";
		// String body =
		// "{\\\"location\\\":{\\\"lat\\\":-38.383494,\\\"lng\\\":33.427262},\\\"accuracy\\\":50,\\\"name\\\":\\\"Rahul
		// Shetty Academy\\\",\\\"phone_number\\\":\\\"(+91) 983 893
		// 3937\\\",\\\"address\\\":\\\"29, side layout, cohen
		// 09\\\",\\\"types\\\":[\\\"shoe
		// park\\\",\\\"shop\\\"],\\\"website\\\":\\\"http://rahulshettyacademy.com\\\",\\\"language\\\":\\\"French-IN\\\"}";
		// Response response=
		String response = given().log().all().queryParam("key", "qaclick123").header("Content-Type", "application/json")
				.body(Payload.AddPlace()).when().post("maps/api/place/add/json").then().assertThat().statusCode(200)
				.body("scope", equalTo("APP")).header("server", "Apache/2.4.52 (Ubuntu)").extract().response()
				.asString();
		System.out.println("please print " + response);

		JsonPath js = new JsonPath(response);// parsing json it will take input as String
		String placeId = js.getString("place_id");
				//get();
		System.out.println(placeId);
		
		
		String newaddress="africa loq22333";
		given().log().all().queryParam("key", "qaclick123").header("Content-Type", "application/json")
		.body("{\"place_id\": \""+placeId+"\",\r\n" + 
				" \"address\" : \""+newaddress+" ,USA \",\r\n" + 
				" \"key\" : \"qaclick123\"\r\n" + 
				"}")
		//Update place		
		
.when().put("maps/api/place/update/json")
.then().assertThat().log().all().statusCode(200).body("msg", equalTo("Address successfully updated"));
		
	
	//Get place
		
		String getPlaceResponse=given().log().all().queryParam("key", "qaclick123")
		.queryParam("place_id",  placeId)
		.when().get("maps/api/place/get/json")
		.then().assertThat().log().all().statusCode(200).extract().response().asString();
		  
		
		JsonPath js1=new JsonPath(getPlaceResponse);
		String actualaddress=js1.getString("address");
		System.out.println(actualaddress);
		Assert.assertEquals(actualaddress, newaddress);
		
	}
	
	
	
	
	{

}
}