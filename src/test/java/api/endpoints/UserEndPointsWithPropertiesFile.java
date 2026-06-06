package api.endpoints;

import api.payload.user.CreateUserDTO;
import api.payload.user.DDTestUser;
import api.payload.user.UpdateUserDTO;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import java.util.ResourceBundle;

import static io.restassured.RestAssured.given;

public class UserEndPointsWithPropertiesFile {

    private static ResourceBundle getURL() {
        return ResourceBundle.getBundle("routes");
    }

    public static Response createUser(CreateUserDTO payload) {
        Response response = given()
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .body(payload)
                .when()
                .post(getURL().getString("post_url"));
        return response;
    }

    public static Response createUser(DDTestUser payload) {
        Response response = given()
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .body(payload)
                .when()
                .post(getURL().getString("post_url"));
        return response;
    }

    public static Response getUser(String userName) {
        Response response = given()
//                .contentType(ContentType.JSON)
//                .accept(ContentType.JSON)
                .pathParam("username", userName)
                .when()
                .get(getURL().getString("get_url"));
        return response;
    }

    public static Response updateUser(String userName, UpdateUserDTO payload) {
        Response response = given()
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .pathParam("username", userName)
                .body(payload)
                .when()
                .put(getURL().getString("update_url"));
        return response;
    }

    public static Response deleteUser(String userName) {
        Response response = given()
                .pathParam("username", userName)
                .when()
                .delete(getURL().getString("delete_url"));
        return response;

    }
}
