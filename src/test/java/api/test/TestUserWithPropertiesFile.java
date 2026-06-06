package api.test;


import api.endpoints.UserEndPointsWithPropertiesFile;
import api.payload.user.CreateUserDTO;
import api.payload.user.UpdateUserDTO;
import com.github.javafaker.Faker;
import io.restassured.response.Response;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class TestUserWithPropertiesFile {
    CreateUserDTO createUserDTO;
    Faker faker;
    public Logger logger;

    @BeforeClass
    public void setup() {
        faker = new Faker();
        createUserDTO = new CreateUserDTO(
                faker.idNumber().hashCode(),
                faker.name().username(),
                faker.name().firstName(),
                faker.name().lastName(),
                faker.internet().safeEmailAddress(),
                faker.internet().password(),
                faker.phoneNumber().cellPhone(),
                0
        );

        logger = LogManager.getLogger(this.getClass());
    }

    @Test(priority = 1)
    public void createUserTest() {
        logger.info("***** User Create Test *****");
        Response userResponse = UserEndPointsWithPropertiesFile.createUser(createUserDTO);
        userResponse.then().log().all();
        Assert.assertEquals(userResponse.getStatusCode(), 200);
        logger.info("***** User Created *****");
    }

    @Test(priority = 2)
    public void getUserTest() {
        logger.info("***** Getting User Info *****");
        Response userResponse = UserEndPointsWithPropertiesFile.getUser(this.createUserDTO.username());
        userResponse.then().log().all();
        Assert.assertEquals(userResponse.getStatusCode(), 200);
        logger.info("***** User Info Retrieved *****");
    }

    @Test(priority = 3)
    public void updateUserTest() {
        UpdateUserDTO updateUserDTO = UpdateUserDTO.builder()
                .id(this.createUserDTO.id())
                .username(this.createUserDTO.username())
                .password(this.createUserDTO.password())
                .phone(this.createUserDTO.phone())
                .email(faker.internet().safeEmailAddress())
                .firstName(faker.name().firstName())
                .lastName(faker.name().lastName())
                .phone(this.createUserDTO.phone())
                .build();

        logger.info("***** Updating User *****");

        Response response = UserEndPointsWithPropertiesFile.updateUser(this.createUserDTO.username(), updateUserDTO);
        response.then().log().all();
        Assert.assertEquals(response.getStatusCode(), 200);

        Response user = UserEndPointsWithPropertiesFile.getUser(this.createUserDTO.username());
        String responseMail = user.getBody().jsonPath().getString("email");
        user.then().log().all();
        Assert.assertEquals(responseMail, updateUserDTO.getEmail());
        Assert.assertEquals(user.getStatusCode(), 200);

        logger.info("***** User Updated *****");

    }

    @Test(priority = 4)
    public void deleteUserTest() {
        logger.info("***** Deleting User *****");
        Response userResponse = UserEndPointsWithPropertiesFile.deleteUser(this.createUserDTO.username());
        userResponse.then().log().all();
        Assert.assertEquals(userResponse.getStatusCode(), 200);
        logger.info("***** User Deleted *****");
    }
}
