package api.test;

import api.endpoints.UserEndPoints;
import api.payload.user.CreateUserDTO;
import com.github.javafaker.Faker;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class UserTest {
    CreateUserDTO createUserDTO;
    Faker faker;
    @BeforeClass
    public void setupData(){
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
    }

    @Test
    public void createUserTest(){
        Response userResponse = UserEndPoints.createUser(createUserDTO);
        userResponse.then().log().all();
        Assert.assertEquals(userResponse.getStatusCode(),200);
    }
}
