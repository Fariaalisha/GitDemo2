import io.restassured.path.json.JsonPath;

public class DummyMockAPi {

	public static void main(String[] args) {

		JsonPath js = new JsonPath(Payload.CoursePrice());

		// print No of courses returned by API

		int count = js.getInt("courses.size()");
		System.out.println(count);

		// print purchace amount

		int totalAmount = js.getInt("dashboard.purchaseAmount");
		System.out.println(totalAmount);

		// print title of the first course

		String titleFirstCourse = js.get("courses[0].title");
		System.out.println(titleFirstCourse);

		// print all course title and their prices

		for (int i = 0; i < count; i++) {
			String courseTitle = js.get("courses[" + i + "].title");
			System.out.println(js.get("courses[" + i + "].price").toString());
			System.out.println(courseTitle);
		}

		// print all the copies by RPA

		System.out.println("print number of copies sold by RPA");
		for (int i = 0; i < count; i++) {
			String courseTitle = js.get("courses[" + i + "].title");
			if (courseTitle.equalsIgnoreCase("RPA") || courseTitle.equalsIgnoreCase("Appium")) {
				// copies sold
				int copies = (js.get("courses[" + i + "].copies"));
				System.out.println(copies);
				
			}

			
		
		}
	}
	

}