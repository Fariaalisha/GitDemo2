import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.path.json.JsonPath;

public class SumValidation {
	@Test
	
	public void sumOfCourses() {
		int sum=0;
		
		JsonPath js = new JsonPath(Payload.CoursePrice());
		int count = js.getInt("courses.size()");
		
		for (int i=0;i<count;i++) {
			
			int prices=js.getInt("courses["+i+"].price");
			int copies=js.getInt("courses["+i+"].copies");
			int amount=prices*copies;
			System.out.println(amount);
			sum=sum+amount;
		}
		System.err.println(sum);
		
		int purchaseamount=js.getInt("dashboard.purchaseAmount");	
		
		Assert.assertEquals(sum, purchaseamount);
		}
	

}
