package API;

import io.restassured.response.Response;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import static io.restassured.RestAssured.given;
import static org.junit.jupiter.api.Assertions.*;


public class PetStoreApiTest {
    private final static String URL = "https://petstore.swagger.io/v2/";

    @Test
    public void findByStatus() { //Метод Get
        Specifications.installSpecification(Specifications.requestSpec(URL), Specifications.responseSpecOK200());
        List<Pet> pets = given()
                .param("status", "available")
                .when()
                .get("pet/findByStatus")
                .then()
                .log().all()
                .extract()
                .body()
                .jsonPath()
                .getList("", Pet.class);
        assertNotNull(pets, "Список питомцев не должен быть null"); //проверяем что список не пустой
        assertTrue(pets.size() > 0, "Количество питомцев должно быть больше 0"); //проверяем размер списка

        for (Pet pet : pets) {
            assertNotNull(pet.getId(), "ID питомца не должен быть null");
            assertEquals("available", pet.getStatus(), "Статус должен быть 'available'");
        }

        System.out.println("Успешно найдено " + pets.size() + " питомцев");
    }

    @Test
    public void AddNewPet() { //Post запрос по созданию уникального питомцы
        Specifications.installSpecification(Specifications.requestSpec(URL), Specifications.responseSpecOK200());
        Long uniqueId = System.currentTimeMillis() % 1000000L;
        String petName = "TestDog_" + uniqueId; //создаем уникального питомца

        Pet newPet = new Pet();
        Long petId = 0L;
        newPet.setId(petId);
        newPet.setName(petName);
        newPet.setStatus("available");
        newPet.setPhotoUrls(Arrays.asList("lifecycle.jpg"));

        Pet createdPet = given()
                .body(newPet)
                .when()
                .post("pet")
                .then()
                .extract()
                .as(Pet.class);

        assertEquals(petName, createdPet.getName());
        System.out.println("1. Питомец создан: " + createdPet.getName());

    }

    @Test
    public void putPetTest() {
        System.out.println("=== Надежный тест PUT ===");

        // Шаг 1: Создаем питомца
        Long petId = System.currentTimeMillis() % 1000000L;

        Pet createPet = new Pet();
        createPet.setId(petId);
        createPet.setName("BeforeUpdate_" + petId);
        createPet.setStatus("available");
        createPet.setPhotoUrls(Arrays.asList("before.jpg"));

        // Создаем через POST
        given()
                .baseUri(URL)
                .contentType("application/json")
                .body(createPet)
                .post("pet")
                .then()
                .statusCode(200);

        System.out.println("Шаг 1: Питомец создан, ID: " + petId);

        // Шаг 2: Проверяем что питомец создан
        Response getResponse = given()
                .baseUri(URL)
                .get("pet/" + petId);

        assertEquals(200, getResponse.getStatusCode(),
                "Питомец должен существовать после создания");

        // Шаг 3: Обновляем через PUT
        Pet updatePet = new Pet();
        updatePet.setId(petId);
        updatePet.setName("AfterUpdate_" + petId);
        updatePet.setStatus("sold");
        updatePet.setPhotoUrls(Arrays.asList("after.jpg"));

        Response putResponse = given()
                .baseUri(URL)
                .contentType("application/json")
                .body(updatePet)
                .when()
                .put("pet");

        // Проверяем статус код PUT
        assertEquals(200, putResponse.getStatusCode(),
                "PUT должен вернуть 200 для успешного обновления");

        Pet updatedPet = putResponse.as(Pet.class);

        // Шаг 4: Проверяем обновленные данные
        assertNotNull(updatedPet);
        assertEquals(petId, updatedPet.getId());
        assertEquals("AfterUpdate_" + petId, updatedPet.getName());
        assertEquals("sold", updatedPet.getStatus());

        System.out.println("Шаг 4: PUT успешен, питомец обновлен");

        // Шаг 5: Дополнительная проверка через GET
        Response finalGetResponse = given()
                .baseUri(URL)
                .get("pet/" + petId);

        assertEquals(200, finalGetResponse.getStatusCode());

        Pet finalPet = finalGetResponse.as(Pet.class);
        assertEquals("AfterUpdate_" + petId, finalPet.getName());
        assertEquals("sold", finalPet.getStatus());

        System.out.println("Шаг 5: Проверка через GET подтвердила обновление");
        System.out.println("=== Тест PUT завершен успешно ===");
    }

    @Test
    public void DeletePet() { // DELETE метод
        Specifications.installSpecification(Specifications.requestSpec(URL), Specifications.responseSpecOK200());

        // Используем ID который уже существует
        Long petId = 1L;

        // Пытаемся удалить питомца
        given()
                .header("api_key", "special-key")
                .when()
                .delete("pet/" + petId)
                .then()
                .log().all();

        System.out.println("DELETE запрос отправлен для petId: " + petId);
    }
}





