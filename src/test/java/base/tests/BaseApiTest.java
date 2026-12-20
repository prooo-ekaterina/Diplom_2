package base.tests;

import io.restassured.RestAssured;
import org.junit.After;
import org.junit.Before;

import static steps.UserSteps.deleteUser;

public class BaseApiTest {

    protected String accessToken;

    @Before
    public void setUp() {
        RestAssured.baseURI = "https://qa-stellarburgers.education-services.ru";
    }

    @After
    public void tearDown() {
        if (accessToken != null) {
            deleteUser(accessToken);
            accessToken = null;
        }
    }
}
