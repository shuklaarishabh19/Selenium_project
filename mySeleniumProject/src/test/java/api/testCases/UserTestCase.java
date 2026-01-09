package api.testCases;

import api.endPoints.ApiClient;
import api.endPoints.Routes;
import api.payload.UserPayload;
import com.github.javafaker.Faker;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;

public class UserTestCase {

    UserPayload userPayload;
    Faker faker;
    String userName;
    ApiClient apiClient;

    @BeforeClass
    public void beforeClass() {
        userPayload = new UserPayload();
        faker = new Faker();
        apiClient = new ApiClient();

        userPayload.setId(faker.idNumber().hashCode());
        userPayload.setUsername(faker.name().username());
        userPayload.setFirstName(faker.name().firstName());
        userPayload.setLastName(faker.name().lastName());
        userPayload.setEmail(faker.internet().emailAddress());
        userPayload.setPassword(faker.internet().password());
        userPayload.setPhone(faker.phoneNumber().phoneNumber());
    }

    @Test(priority = 1)
    public void testPostUser() {
        Response response = apiClient.post(Routes.petStore_user_post_url, userPayload);
        System.out.println("Test Post User :");
        response.then().log().all();
        userName = response.jsonPath().getString("username");
        Assert.assertEquals(response.getStatusCode(), 200);
    }

    @Test(priority = 2)
    public void testGetUser() {
        Map<String, String> pathParams = new HashMap<>();
        pathParams.put("username", userName);

        Response response = apiClient.get(Routes.petStore_user_get_url, null, pathParams, null);
        System.out.println("Test Get User :");
        response.then().log().all();

        Assert.assertEquals(response.getStatusCode(), 200);
    }

    @Test(priority = 3)
    public void testPutUser() {
        Map<String, String> pathParams = new HashMap<>();
        pathParams.put("username", userPayload.getUsername());

        userPayload.setFirstName(faker.name().firstName());
        Response response = apiClient.put(Routes.petStore_user_put_url, null, pathParams, null, userPayload);
        System.out.println("Test Put User :");
        response.then().log().all();

        Assert.assertEquals(response.getStatusCode(), 200);
    }

    @Test(priority = 4)
    public void testDeleteUser() {
        Map<String, String> pathParams = new HashMap<>();
        pathParams.put("username", userPayload.getUsername());

        Response response = apiClient.delete(Routes.petStore_user_delete_url, null, pathParams, null);
        System.out.println("Test Delete User :");
        response.then().log().all();

        Assert.assertEquals(response.getStatusCode(), 200);
    }
}
