import files.payload;
import io.restassured.path.json.JsonPath;

public class ComplexJasonParse {
    public static void main(String[] args) {

        JsonPath js = new JsonPath(payload.CoursePrice());

        //Print No of courses returned by API
        int count =js.getInt("courses.size()");
        System.out.println("No of courses: " + count);

        // Print Purchase Amount
        int purchaseAmount = js.getInt("dashboard.purchaseAmount");
        System.out.println("Purchase Amount: " + purchaseAmount);

        // Print Title of the first course
        String titleFirstCourse =js.get("courses[0].title");
        System.out.println("Title of the first course: " + titleFirstCourse);

        // Print All course titles and their respective Prices
        for(int i=0; i<count; i++) {
            String courseTitles = js.get("courses["+i+"].title");
            int coursePrices = js.get("courses["+i+"].price");
            System.out.println("Course Title: " + courseTitles);
            System.out.println("Course Price: " + coursePrices);
        }

        for(int i=0; i<count; i++) {
            String courseTitles = js.get("courses["+i+"].title");
            if(courseTitles.equalsIgnoreCase("RPA")) {
                int copies = js.get("courses["+i+"].copies");
                System.out.println("Copies sold by RPA course: " + copies);
                break;
            }
        }

        int sumTotal = 0;
        for(int i=0; i<count; i++) {
            String courseTitles = js.get("courses["+i+"].title");
            int coursePrice = js.get("courses["+i+"].price");
            int courseCopies = js.get("courses["+i+"].copies");

            int totalAmountForCourse = coursePrice * courseCopies;
            System.out.println("Total Amount for " + courseTitles + ": " + totalAmountForCourse);

            sumTotal += totalAmountForCourse;
        }
        System.out.println("Sum of all course totals: " + sumTotal);
    }

}
