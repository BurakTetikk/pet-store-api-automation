package api.test;

import api.endpoints.UserEndPoints;
import api.payload.user.DDTestUser;
import api.utilities.DataProviders;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DDTest {

    @Test(priority = 1, dataProvider = "Data", dataProviderClass = DataProviders.class)
    public void testPostUser(
            String userId,
            String userName,
            String firstName,
            String lastName,
            String email,
            String password,
            String phone
    ) {

        DDTestUser userPayload = new DDTestUser(Long.parseLong(userId), userName, firstName, lastName, email, password, phone);

        Response userResponse = UserEndPoints.createUser(userPayload);
        Assert.assertEquals(userResponse.getStatusCode(),200);
    }

    @Test(priority = 2, dataProvider = "UserNames",  dataProviderClass = DataProviders.class)
    public void deleteUserTest(String userName){
        Response userResponse = UserEndPoints.deleteUser(userName);
        Assert.assertEquals(userResponse.getStatusCode(),200);
    }
}
