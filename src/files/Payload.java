package files;

public class Payload {

	
	public static String AddPlace() {
		return "{\r\n" + 
				"    \"location\" :{\r\n" + 
				"        \"lat\" : -38.383494,\r\n" + 
				"        \"lng\" : 33.427262\r\n" + 
				"\r\n" + 
				"    },\r\n" + 
				"    \"accuracy\" : 50,\r\n" + 
				"    \"name\" :\"Rahul Shetty Academy\", \r\n" + 
				"    \"phone_number\" :\"(+91) 983 893 3937\",\r\n" + 
				"    \"address\" : \"29, side layout ,cohen 09\",\r\n" + 
				"    \"types\": [\"shoe park\" , \"shop\"],\r\n" + 
				"\r\n" + 
				"\"website\" : \"http://rahulshettyacademy.com\",\r\n" + 
				"\"language\": \"French-IN\"\r\n" + 
				"}";
		
	}
	
	
	public static String Addbook()
	{
		String payload="{\r\n"
			+ "   \"name\":\"Learn Appium automation with java\",\r\n"
			+ "   \"isbn\":\"bczdmm\",\r\n"
			+ "   \"aisle\":\"227a87\",\r\n"
			+ "   \"author\":\"John foe\"\r\n"
			+ "\r\n"
			+ "";
		return payload;



	}
}
