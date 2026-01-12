package com.Basics;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import utilitiesfiles.payload;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import org.testng.Assert;

  public class Basics {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		// Coding starts from here
		
		//We are going to Test ADD PLACE API here and will validate if ADD Place API is working as expected or now
		// REST Assured works on 3 PRINCIPALs
		
		// GIVEN- All the input are required to test the API will be put in under GIVEN.
		// WHEN- we submit the request.== Resource of the API and http method will only come in WHEN method rest all input are provided in GIVEN.
		// THEN -Validate the response.
		
		RestAssured.baseURI="https://rahulshettyacademy.com";
		String response=given().log().all().queryParam("key", "qaclick").header("Content-Type","application/json")
		.body(payload.AddPlace()).when().post("maps/api/place/add/json")
		.then().assertThat().statusCode(200).body("scope",equalTo("APP"))
		.header("server",equalTo("Apache/2.4.52 (Ubuntu)")).extract().response().asString();
		System.out.println("The Response recevied is "+response);
	
	
		// Next Test case is to 
		// Add Place ---> UPdate address with new place--->Get Place to validate if new address is updated 
	
		JsonPath js=new JsonPath(response); // for Parshing Json
		//System.out.print("The converted value of Json from String is "+js);
		String placeId=js.getString("place_id");
		String scope=js.getString("scope");
		System.out.println(placeId);
		System.out.println(scope);
		
		
		//Update Place
		String newAddress="Testing Update Place API INDIA";
		given().log().all().queryParam("key", "qaclick123").header("Content-type","application/json")
		.body("{\r\n"
				+ "\"place_id\":\""+placeId+"\",\r\n"
				+ "\"address\":\""+newAddress+"\",\r\n"
				+ "\"key\":\"qaclick123\"\r\n"
				+ "}")
		.when().put("maps/api/place/update/json")
		.then().assertThat().log().all().statusCode(200).body("msg", equalTo("Address successfully updated"));
		
		//Get Place to validate if new address is updated
		
		String updatedresponse=given().log().all().queryParam("key", "qaclick123").queryParam("place_id", placeId)
		.when().get("/maps/api/place/get/json")
		.then().log().all().assertThat().statusCode(200)
		.extract().response().asString();
		
		JsonPath js1=new JsonPath(updatedresponse);
		String updatedAdress=js1.getString("address");
		System.out.println(updatedAdress);
		
		Assert.assertEquals(updatedAdress, newAddress);
		// In Order to user Assertion , we need to use testNG Jar
		
		
		
		
		
	}

}
