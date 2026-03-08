package com.petstore.tests;

import com.petstore.endpoints.PetEndpoint;
import com.petstore.models.Category;
import com.petstore.models.Pet;
import com.petstore.models.Tag;
import io.qameta.allure.*;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import java.util.List;
import java.util.UUID;

import static org.hamcrest.Matchers.*;

@Epic("Petstore API")
@Feature("Pet CRUD Operations")
public class PetCrudTest extends BaseApiTest {

    // ==================== Positive Tests ====================

    @Test(description = "POST /pet - Create a new pet")
    @Description("Create a new pet via POST /pet and verify response contains correct id, name and status")
    @Severity(SeverityLevel.BLOCKER)
    public void testCreatePet() {
        Pet pet = randomPet();

        PetEndpoint.createPet(pet)
                .then()
                .statusCode(200)
                .body("id", equalTo(pet.id()))
                .body("name", equalTo(pet.name()))
                .body("status", equalTo("available"));
    }

    @Test(description = "GET /pet/{petId} - Get created pet")
    @Description("Create a pet, then retrieve it via GET /pet/{petId} and verify all fields match")
    @Severity(SeverityLevel.CRITICAL)
    public void testGetPet() {
        Pet pet = createPetAndReturn();

        PetEndpoint.getPet(pet.id())
                .then()
                .statusCode(200)
                .body("id", equalTo(pet.id()))
                .body("name", equalTo(pet.name()))
                .body("status", equalTo(pet.status()));
    }

    @Test(description = "PUT /pet - Update pet")
    @Description("Create a pet, update its name and status via PUT /pet, and verify changes are persisted")
    @Severity(SeverityLevel.CRITICAL)
    public void testUpdatePet() {
        Pet original = createPetAndReturn();
        Pet updated = new Pet(original.id(), original.category(), "UpdatedDog", original.photoUrls(), original.tags(), "sold");

        PetEndpoint.updatePet(updated)
                .then()
                .statusCode(200)
                .body("id", equalTo(original.id()))
                .body("name", equalTo("UpdatedDog"))
                .body("status", equalTo("sold"));

        PetEndpoint.getPet(original.id())
                .then()
                .statusCode(200)
                .body("name", equalTo("UpdatedDog"))
                .body("status", equalTo("sold"));
    }

    @Test(description = "DELETE /pet/{petId} - Delete pet")
    @Description("Create a pet, delete it via DELETE /pet/{petId}, and verify it no longer exists")
    @Severity(SeverityLevel.CRITICAL)
    public void testDeletePet() {
        Pet pet = createPetAndReturn();

        PetEndpoint.deletePet(pet.id())
                .then()
                .statusCode(200);

        PetEndpoint.getPet(pet.id())
                .then()
                .statusCode(404);
    }

    @Test(description = "GET /pet/findByStatus?status=available - Find pets by status")
    @Description("Find pets by status 'available' and verify all returned pets have correct status")
    @Severity(SeverityLevel.NORMAL)
    public void testFindByStatus() {
        PetEndpoint.findByStatus("available")
                .then()
                .statusCode(200)
                .body("size()", greaterThan(0))
                .body("status", everyItem(equalTo("available")));
    }

    // ==================== Negative Tests ====================

    @Test(description = "GET /pet/{invalidId} - Get non-existing pet returns 404")
    @Description("Attempt to retrieve a non-existing pet and verify 404 response")
    @Severity(SeverityLevel.NORMAL)
    public void testGetNonExistingPet() {
        PetEndpoint.getPet(999999999L)
                .then()
                .statusCode(404);
    }

    @Test(description = "POST /pet - Create pet with invalid body")
    @Description("Send invalid JSON body to POST /pet and verify error response")
    @Severity(SeverityLevel.NORMAL)
    public void testCreatePetWithInvalidBody() {
        Response response = io.restassured.RestAssured.given()
                .header("Content-Type", "application/json")
                .body("invalid json body")
                .when()
                .post("/pet");

        response.then().statusCode(anyOf(equalTo(400), equalTo(500)));
    }

    @Test(description = "DELETE /pet/{invalidId} - Delete already deleted pet returns 404")
    @Description("Create a pet, delete it, then attempt to delete again and verify 404 response")
    @Severity(SeverityLevel.MINOR)
    public void testDeleteNonExistingPet() {
        Pet pet = createPetAndReturn();

        PetEndpoint.deletePet(pet.id())
                .then()
                .statusCode(200);

        PetEndpoint.deletePet(pet.id())
                .then()
                .statusCode(404);
    }

    // ==================== Helpers ====================

    private Pet randomPet() {
        String suffix = UUID.randomUUID().toString().substring(0, 8);
        long id = System.currentTimeMillis();
        return new Pet(
                id,
                new Category(1, "Dogs"),
                "TestDog-" + suffix,
                List.of("https://example.com/photo.jpg"),
                List.of(new Tag(0, "test-tag")),
                "available"
        );
    }

    private Pet createPetAndReturn() {
        Pet pet = randomPet();
        PetEndpoint.createPet(pet)
                .then()
                .statusCode(200);
        return pet;
    }
}
