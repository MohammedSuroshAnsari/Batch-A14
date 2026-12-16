package com.samplecrud.withBddTest;
import org.json.simple.JSONObject;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
public class SampleTestForCompleteUpdateTest {
	@Test
	public void getDataFromServer() {
JSONObject jsonObj=new JSONObject();
jsonObj.put("createdBy", "Ansari");
jsonObj.put("status", "Created");
jsonObj.put("teamSize", 10);
jsonObj.put("projectName", "Apple 1234");
given().contentType(ContentType.JSON).when().put("http://49.249.28.218:8091/project/NH_PROJ_014").then().assertThat().statusCode(200).log().all();
}
}
