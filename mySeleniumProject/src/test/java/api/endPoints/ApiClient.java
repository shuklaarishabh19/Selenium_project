package api.endPoints;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import java.util.Map;

import static io.restassured.RestAssured.given;

public class ApiClient {

    private final RequestSpecification baseSpec;

    public ApiClient() {
        this.baseSpec = given()
                .accept(ContentType.JSON)
                .contentType(ContentType.JSON);
    }

    public ApiClient(Map<String, ?> defaultHeaders) {
        this.baseSpec = given()
                .accept(ContentType.JSON)
                .contentType(ContentType.JSON)
                .headers(defaultHeaders);
    }

    private RequestSpecification buildRequest(Map<String, ?> headers,
                                              Map<String, ?> pathParams,
                                              Map<String, ?> queryParams,
                                              Object body) {
        RequestSpecification spec = baseSpec;
        if (headers != null && !headers.isEmpty()) spec = spec.headers(headers);
        if (pathParams != null && !pathParams.isEmpty()) spec = spec.pathParams(pathParams);
        if (queryParams != null && !queryParams.isEmpty()) spec = spec.queryParams(queryParams);
        if (body != null) spec = spec.body(body);
        return spec;
    }

    public Response get(String url) {
        return get(url, null, null, null);
    }

    public Response get(String url, Map<String, ?> headers, Map<String, ?> pathParams, Map<String, ?> queryParams) {
        return buildRequest(headers, pathParams, queryParams, null)
                .when()
                .get(url);
    }

    public Response post(String url, Object body) {
        return post(url, null, null, null, body);
    }

    public Response post(String url, Map<String, ?> headers, Map<String, ?> pathParams, Map<String, ?> queryParams, Object body) {
        return buildRequest(headers, pathParams, queryParams, body)
                .when()
                .post(url);
    }

    public Response put(String url, Object body) {
        return put(url, null, null, null, body);
    }

    public Response put(String url, Map<String, ?> headers, Map<String, ?> pathParams, Map<String, ?> queryParams, Object body) {
        return buildRequest(headers, pathParams, queryParams, body)
                .when()
                .put(url);
    }

    public Response delete(String url) {
        return delete(url, null, null, null);
    }

    public Response delete(String url, Map<String, ?> headers, Map<String, ?> pathParams, Map<String, ?> queryParams) {
        return buildRequest(headers, pathParams, queryParams, null)
                .when()
                .delete(url);
    }
}
