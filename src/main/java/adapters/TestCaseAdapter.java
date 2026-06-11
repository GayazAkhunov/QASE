package adapters;

import io.restassured.mapper.ObjectMapperType;
import io.restassured.module.jsv.JsonSchemaValidator;
import models.TestCase.Create.CreateTestCaseRequest;
import models.TestCase.Create.CreateTestCaseResponse;
import models.TestCase.Get.GetTestCaseResponse;

import static io.restassured.RestAssured.given;

public class TestCaseAdapter extends BaseAdapter {

    public static CreateTestCaseResponse createTestCase(CreateTestCaseRequest testCaseRequest, String code,
                                                        int expectedStatus) {
        return given()
                .spec(spec)
                .pathParam("code", code)
                .body(gson.toJson(testCaseRequest))
                .log().all()
                .when()
                .post("/case/{code}")
                .then()
                .body(JsonSchemaValidator.
                        matchesJsonSchemaInClasspath("schema/createTestCaseSchemaResponse.json"))
                .log().all()
                .spec(statusCode(expectedStatus))
                .extract()
                .as(CreateTestCaseResponse.class);
    }

    public static GetTestCaseResponse getTestCase(String code, int id, String schemaPath, int expectedStatus) {
        return given()
                .spec(spec)
                .pathParam("code", code)
                .pathParam("id", id)
                .log().all()
                .when()
                .get("/case/{code}/{id}")
                .then()
                .body(JsonSchemaValidator.matchesJsonSchemaInClasspath(schemaPath))
                .log().all()
                .spec(statusCode(expectedStatus))
                .extract()
                .as(GetTestCaseResponse.class, ObjectMapperType.GSON);
    }
    }