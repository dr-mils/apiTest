import org.testng.annotations.Test;

import files.payload;
import io.restassured.path.json.JsonPath;

public class SumValidation {

    @Test
    public void sumOfCourses() {

        JsonPath js = new JsonPath(payload.CoursePrice());
        int count = js.getInt("courses.size()");
        int sum = 0;

        for(int i=0; i<count; i++){
            int price = js.get("courses["+i+"].price");
            int copies = js.get("courses["+i+"].copies");
            int totalAmount = price * copies;
            System.out.println("Total Amount for course " + i + ": " + totalAmount);
            sum = sum + totalAmount;

        }
        System.out.println("Sum of all course totals: " + sum);

        int purchaseAmount = js.getInt("dashboard.purchaseAmount");
        System.out.println("Purchase Amount from dashboard: " + purchaseAmount);

        assert sum == purchaseAmount : "Sum of course totals does not match purchase amount!";

    }

}
