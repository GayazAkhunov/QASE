package adapters;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class BaseAdapter {

    public static Gson gson = new GsonBuilder()
            .excludeFieldsWithoutExposeAnnotation()
            .setPrettyPrinting()
            .create();
    public static RequestSpecification spec = new RequestSpecBuilder()
            .setContentType(ContentType.JSON)
            .setBaseUri("https://api.qase.io")
            .setBasePath("/v1")
            .addHeader("Token", "85fb13a35365d0c614e6a068b506602769c5f6ec1cd0a49e0d6dfae8b01b6771")
            .build();

    public static ResponseSpecification statusCode(int Code) {
        return new ResponseSpecBuilder()
                .expectStatusCode(Code)
                .build();
    }
}