package files;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import io.restassured.*;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;

public class DynamicJson {

	@Test
	public void addBook() {

		RestAssured.baseURI = "http://216.10.245.166";

		String response = given().log().all().header("Content-Type", "application/json").body(Payload.Addbook()).when()
				.post("/Library/Addbook.php").then().log().all().statusCode(200).extract().response().asString();
		JsonPath js = ReUsableMethods.rawToJson(response);
		String id = js.get("ID");
		System.out.println(id );

	}
	
	
	@DataProvider
	public void getData() {
		
		// array collection of elements
		//multidimensional array=collection of array 
		//new object[][] {array1,array2,array3,}
	}

}
