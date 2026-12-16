package com.samplecrudwithoutBdd;
import org.json.simple.JSONObject;
import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
public class SampleTestForReadTest {
	@Test
	public void getDataFromServer() {
		JSONObject jsonObj=new JSONObject();
		jsonObj.put("createdBy", "Ansari");
		jsonObj.put("status", "Created");
		jsonObj.put("teamSize", 10);
		jsonObj.put("projectName", "Orange 1");
		RequestSpecification req=RestAssured.given();
		req.contentType(ContentType.JSON);
		req.body(jsonObj.toJSONString());
Response resp=RestAssured.get("http://49.249.28.218:8091/addProject");
	System.out.println(resp.prettyPrint());
	resp.then().assertThat().statusCode(201);
	resp.then().log().all();
}
}
