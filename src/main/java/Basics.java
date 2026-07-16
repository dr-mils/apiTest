import io.restassured.*;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import org.testng.Assert;

import files.ReUsableMethods;
import files.payload;

public class Basics {

    public static void main(String[] args) throws IOException {
        System.out.println("Hello, World!");

        RestAssured.baseURI = "https://rahulshettyacademy.com";

        String response = given().log().all().queryParam("key", "qaclick123").header("Content-Type", "application/json")
            .body(payload.AddPlace())
            // .body(new String(Files.readAllBytes(Paths.get("C:\\Users\\Milosz\\GitStuff\\apiTest\\apitest\\src\\test\\java\\files\\AddPlace.json"))))
            .when().post("/maps/api/place/add/json")
            .then().log().all().assertThat().statusCode(200).body("scope", equalTo("APP"))
            .header("Server", "Apache/2.4.52 (Ubuntu)").extract().response().asString();

        System.out.println("LOG: " +response);

        JsonPath js = new JsonPath(response);

        String placeID = js.getString("place_id");

        System.out.println("PLACEID: " + placeID);

        //Update Place

        String newAddress = "Summer Walk, Africa";

        given().log().all().queryParam("key", "qaclick123").header("Content-Type", "application/json")
        .body("{\n" + //
                        "  \"place_id\": \""+placeID+"\",\n" + //
                        "  \"address\": \""+newAddress+"\",\n" + //
                        "  \"key\": \"qaclick123\"\n" + //
                        "}")
        .when().put("/maps/api/place/update/json")
        .then().assertThat().log().all().statusCode(200).body("msg", equalTo("Address successfully updated"));

        //Get Place

        String getPlaceResponse = given().log().all().queryParam("key", "qaclick123")
        .queryParam("place_id", placeID)
        .when().get("/maps/api/place/get/json")
        .then().assertThat().log().all().statusCode(200).extract().response().asString();

        JsonPath js1 = ReUsableMethods.rawToJson(getPlaceResponse);
        
        String actualAddress = js1.getString("address");
        System.out.println("ACTUAL ADDRESS: " + actualAddress);

        Assert.assertEquals(actualAddress, newAddress);

    }

}
