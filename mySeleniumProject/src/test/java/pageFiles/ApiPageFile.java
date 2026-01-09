package pageFiles;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.response.Response;
import org.json.JSONObject;
import org.json.JSONTokener;
import utils.TestContext;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import static io.restassured.RestAssured.given;

public class ApiPageFile {

    private final TestContext testContext;
    Response response;

    public ApiPageFile(TestContext testContext) {
        this.testContext = testContext;
    }

    public void hitPostApiToCreateUser() throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        File file = new File("src/test/resources/testData/jsonFiles/reqresUser.json");

        String requestBody = mapper.writeValueAsString(mapper.readTree(file));

        response = given()
                .header("Content-Type", "application/json")
                .header("x-api-key", "reqres-free-v1")
                .baseUri("https://reqres.in")
                .body(requestBody)
                .when()
                .post("/api/users");
    }

    public int getApiStatusCode() {
        response.then().log().status();
        response.then().log().body();
        return response.getStatusCode();
    }
}
