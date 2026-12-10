package com.automation.api;

import com.automation.config.ConfigReader;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;

import static io.restassured.http.ContentType.JSON;

public final class ApiSpecifications {
    private ApiSpecifications() {}

    public static RequestSpecification bookingRequestSpec() {
        return new RequestSpecBuilder()
                .setBaseUri(ConfigReader.get("api.baseUrl"))
                .setContentType(JSON)
                .setAccept(JSON)
                .build();
    }
}
