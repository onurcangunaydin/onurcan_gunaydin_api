package com.petstore.endpoints;

import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class PetEndpoint {

    private static final String PET_PATH = "/pet";
    private static final String PET_BY_ID_PATH = "/pet/{petId}";
    private static final String PET_FIND_BY_STATUS_PATH = "/pet/findByStatus";

    public static Response createPet(Object pet) {
        return given()
                .header("Content-Type", "application/json")
                .body(pet)
                .when()
                .post(PET_PATH);
    }

    public static Response getPet(long petId) {
        return given()
                .pathParam("petId", petId)
                .when()
                .get(PET_BY_ID_PATH);
    }

    public static Response updatePet(Object pet) {
        return given()
                .header("Content-Type", "application/json")
                .body(pet)
                .when()
                .put(PET_PATH);
    }

    public static Response deletePet(long petId) {
        return given()
                .pathParam("petId", petId)
                .when()
                .delete(PET_BY_ID_PATH);
    }

    public static Response findByStatus(String status) {
        return given()
                .queryParam("status", status)
                .when()
                .get(PET_FIND_BY_STATUS_PATH);
    }
}
