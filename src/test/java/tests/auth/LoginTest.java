package tests.auth;

import body.auth.LoginBody;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.json.simple.JSONObject;
import org.testng.annotations.Test;
import utils.ConfigReader;

import java.io.FileWriter;
import java.io.IOException;

public class LoginTest {

    //Hit endpoint url auth
    @Test
    public void loginTest() throws IOException{
        //ambil method dari di src/main/utils/configReader (ambil base Url dari config.properties)
        RestAssured.baseURI = ConfigReader.getProperty("baseUrl");

        //generate payload login
        //ambil payload dari method di src/main/java/body/auth
        LoginBody loginBody = new LoginBody();

        //Hit endpoint
        Response response = RestAssured.given()
                .header("Content-Type", "application/json")
                .body(loginBody.loginData().toString())
                .when()
                .post("v1/login")
                .then()
                .extract().response();

        System.out.println("Response: " + response.asString());
        //Assertion
        //Extract t
        String token = response.jsonPath().getString("data.token");
        System.out.println("Token: " + token);

        //Simpan token di suatu tempat (env)
        JSONObject tokenJson = new JSONObject();
        tokenJson.put("token", token);

        try (FileWriter file = new FileWriter("src/resources/json/token.json")){
            file.write(tokenJson.toJSONString());
            file.flush();
        }
        System.out.println("Token berhasil disimpan di src/resources/json/token.json");

        //put token into json folder
    }

}
