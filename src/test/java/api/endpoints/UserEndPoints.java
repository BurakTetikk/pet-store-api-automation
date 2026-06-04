package api.endpoints;

import api.payload.user.CreateUserDTO;
import api.payload.user.DDTestUser;
import api.payload.user.UpdateUserDTO;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class UserEndPoints {

    public static Response createUser(CreateUserDTO payload) {
        Response response = given()
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .body(payload)
                .when()
                .post(Routes.USER_POST_URL);
        return response;
    }

    public static Response createUser(DDTestUser payload) {
        Response response = given()
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .body(payload)
                .when()
                .post(Routes.USER_POST_URL);
        return response;
    }

    public static Response getUser(String userName) {
        Response response = given()
//                .contentType(ContentType.JSON)
//                .accept(ContentType.JSON)
                .pathParam("username", userName)
                .when()
                .get(Routes.USER_GET_URL);
        return response;
    }

    public static Response updateUser(String userName, UpdateUserDTO payload) {
        Response response = given()
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .pathParam("username", userName)
                .body(payload)
                .when()
                .put(Routes.USER_UPDATE_URL);
        return response;
    }

    public static Response deleteUser(String userName) {
        Response response = given()
                .pathParam("username", userName)
                .when()
                .delete(Routes.USER_DELETE_URL);
        return response;

    }
}
