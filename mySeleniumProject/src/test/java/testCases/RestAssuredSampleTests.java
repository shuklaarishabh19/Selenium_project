package testCases;


import api.endPoints.ApiClient;
import io.restassured.response.Response;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class RestAssuredSampleTests {

    private static final String BASE_URI = "https://reqres.in";
    private static final String BASE_PATH_USERS = "/api/users";
    private ApiClient apiClient = new ApiClient();

    @Test(priority = 1)
    public void testCreateUser() {
        JSONObject requestBody = new JSONObject();
        requestBody.put("name", "ManishY");
        requestBody.put("job", "Engineer");

        Map<String, String> headers = new HashMap<>();
        headers.put("x-api-key", "reqres-free-v1");

        Response response = apiClient.post(BASE_URI + BASE_PATH_USERS, headers, null, null, requestBody.toString());

        response.then().log().body();
        Assert.assertEquals(response.getStatusCode(), 201);
    }

    @Test(priority = 2)
    public void testGetUser() {
        Map<String, String> queryParam = new HashMap<>();
//        queryParam.put("page", "2");
        queryParam.put("id", "1");

        Map<String, String> headers = new HashMap<>();
        headers.put("x-api-key", "reqres-free-v1");

        Response response = apiClient.get(BASE_URI + BASE_PATH_USERS, headers, null, queryParam);

        JSONObject jsonObject = new JSONObject(response.getBody().asString());
        System.out.println(jsonObject.get("data"));
        JSONObject jsonObject1 = jsonObject.getJSONObject("data");
        System.out.println(jsonObject1.get("id"));

    }


    @Test(priority = 3)
    public void testUpdateUser() {
        HashMap<String, String> requestBody = new HashMap<>();
        requestBody.put("name", "ManishYadav");
        requestBody.put("job", "Engineer");

        Map<String, String> queryParam = new HashMap<>();
        queryParam.put("id", "2");

        Map<String, String> headers = new HashMap<>();
        headers.put("x-api-key", "reqres-free-v1");

        Response response = apiClient.put(BASE_URI + BASE_PATH_USERS, headers, null, queryParam, requestBody);

        response
                .then()
                .log().all()
                .log().status()
                .statusCode(200)
                .body("name", equalTo("ManishYadav"))
                .body("job", equalTo("Engineer"));

    }

    @Test(priority = 4)
    public void testDeleteUser() {
        given()
                .header("x-api-key", "reqres-free-v1")
                .baseUri("https://reqres.in")
                .queryParam("page", "2")
                .when()
                .delete("/api/users/")
                .then()
                .log().status()
                .statusCode(204);
    }
}
